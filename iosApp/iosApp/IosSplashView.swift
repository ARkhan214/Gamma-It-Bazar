import SwiftUI

/// Gamma IT Bazar iOS Native Splash Screen
///
/// White background with centered logo (160pt x 160pt), matching Android visual identity.
struct IosSplashView: View {
    var body: some View {
        ZStack {
            Color.white
                .edgesIgnoringSafeArea(.all)

            Image("gamma_it_bazar_logo")
                .resizable()
                .aspectRatio(contentMode: .fit)
                .frame(width: 160, height: 160)
        }
    }
}

struct IosSplashView_Previews: PreviewProvider {
    static var previews: some View {
        IosSplashView()
    }
}

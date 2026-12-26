import SwiftUI

/// Gamma IT Bazar iOS Native Splash Screen
///
/// White background with centered logo (160pt x 160pt), matching Android visual identity.
struct IosSplashView: View {
    var body: some View {
        ZStack {
            Color.white
                .edgesIgnoringSafeArea(.all)

            VStack(spacing: 16) {
                Image(systemName: "bag.circle.fill")
                    .resizable()
                    .aspectRatio(contentMode: .fit)
                    .frame(width: 160, height: 160)
                    .foregroundColor(Color(red: 0.92, green: 0.15, blue: 0.15))

                Text("Gamma IT Bazar")
                    .font(.system(size: 24, weight: .bold))
                    .foregroundColor(Color(red: 0.92, green: 0.15, blue: 0.15))
            }
        }
    }
}

struct IosSplashView_Previews: PreviewProvider {
    static var previews: some View {
        IosSplashView()
    }
}

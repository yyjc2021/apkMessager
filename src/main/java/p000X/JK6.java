package p000X;

import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public abstract class JK6 {
    public static final C40942JYw A00;
    public static final C40942JYw A01;
    public static final C40942JYw A02;
    public static final C40942JYw A03;
    public static final C40942JYw A04;
    public static final C40942JYw A05;
    public static final C40942JYw A06;
    public static final C40942JYw A07;
    public static final C40942JYw A08;
    public static final C40942JYw A09;
    public static final C40942JYw A0A;

    static {
        C03R c03rA17 = C18N.A17("none", null);
        C03R c03rA172 = C18N.A17("as circle", C53V.A05);
        Boolean boolA0K = AnonymousClass001.A0K();
        A09 = new C40942JYw("Rounding", AbstractC16250gj.A1H(c03rA17, c03rA172, C18N.A17("corner radius", C53U.A00(20.0f)), C18N.A17("different radii", C53U.A01(0.0f, 20.0f, 30.0f, 40.0f))), C44023KpL.A00);
        A02 = new C40942JYw("Border", AbstractC16250gj.A1H(C18N.A17("none", null), C18N.A17("red border", new JZA(20.0f, 0.0f, -65536, false)), C18N.A17("blue border", new JZA(40.0f, 0.0f, -16776961, false)), C18N.A17("border with no padding", new JZA(20.0f, 0.0f, -16711936, false)), C18N.A17("border with small padding", new JZA(20.0f, 10.0f, -16711936, false)), C18N.A17("border with same padding", new JZA(20.0f, 20.0f, -16711936, false)), C18N.A17("border with more padding", new JZA(20.0f, 40.0f, -16711936, false))), C44016KpE.A00);
        C03R c03rA173 = C18N.A17("center", C18N.A17(InterfaceC84623wX.A00, null));
        C03R c03rA174 = C18N.A17("center_crop", C18N.A17(InterfaceC84623wX.A01, null));
        C03R c03rA175 = C18N.A17("center_inside", C18N.A17(InterfaceC84623wX.A02, null));
        C03R c03rA176 = C18N.A17("fit_center", C18N.A17(InterfaceC84623wX.A05, null));
        C03R c03rA177 = C18N.A17("fit_start", C18N.A17(InterfaceC84623wX.A07, null));
        C03R c03rA178 = C18N.A17("fit_end", C18N.A17(InterfaceC84623wX.A06, null));
        C03R c03rA179 = C18N.A17("fit_xy", C18N.A17(InterfaceC84623wX.A09, null));
        InterfaceC84623wX interfaceC84623wX = InterfaceC84623wX.A0B;
        A0A = new C40942JYw("Scale type", AbstractC16250gj.A1H(c03rA173, c03rA174, c03rA175, c03rA176, c03rA177, c03rA178, c03rA179, C18N.A17("focus_crop (0, 0)", C18N.A17(interfaceC84623wX, new PointF(0.0f, 0.0f))), C18N.A17("focus_crop (1, 0.5)", C18N.A17(interfaceC84623wX, AbstractC36435HSq.A0X(1.0f, 0.5f))), C18N.A17(StrictModeDI.empty, new C03R(null, null))), C44024KpM.A00);
        C03R c03rA1710 = C18N.A17("none", new PorterDuffColorFilter(0, PorterDuff.Mode.ADD));
        PorterDuff.Mode mode = PorterDuff.Mode.DARKEN;
        C03R c03rA1711 = C18N.A17("red", new PorterDuffColorFilter(-65536, mode));
        C03R c03rA1712 = C18N.A17("green", new PorterDuffColorFilter(-16711936, mode));
        C03R c03rA1713 = C18N.A17("blue", new PorterDuffColorFilter(-16776961, mode));
        PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_ATOP;
        A03 = new C40942JYw("Color filter", AbstractC16250gj.A1H(c03rA1710, c03rA1711, c03rA1712, c03rA1713, C18N.A17("tint: black", new PorterDuffColorFilter(-16777216, mode2)), C18N.A17("tint: white", new PorterDuffColorFilter(-1, mode2)), C18N.A17("tint: gray", new PorterDuffColorFilter(-7829368, mode2)), C18N.A17("tint: red", new PorterDuffColorFilter(-65536, mode2)), C18N.A17("tint: green", new PorterDuffColorFilter(-16711936, mode2)), C18N.A17("tint: blue", new PorterDuffColorFilter(-16776961, mode2))), C44017KpF.A00);
        A04 = new C40942JYw("Fading", AbstractC16250gj.A1H(C18N.A17("none", 0), C18N.A17("50 ms", 50), C18N.A17("100 ms", 100), C18N.A17("200 ms", 200), C18N.A17("500 ms", 500), C18N.A17("1000 ms", Integer.valueOf(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE)), C18N.A17("2000 ms", 2000), C18N.A17("5000 ms", 5000), C18N.A17("10000 ms", Integer.valueOf(HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS))), C44018KpG.A00);
        A00 = new C40942JYw("Autoplay", AbstractC16250gj.A1H(AbstractC22356AkH.A1b("on", boolA0K, C18N.A17("off", false))), C44014KpC.A00);
        EnumC1287164q[] enumC1287164qArrValues = EnumC1287164q.values();
        ArrayList arrayListA0u = AnonymousClass001.A0u(enumC1287164qArrValues.length);
        for (EnumC1287164q enumC1287164q : enumC1287164qArrValues) {
            AbstractC22356AkH.A1V(enumC1287164q.name(), enumC1287164q, arrayListA0u);
        }
        A01 = new C40942JYw("Bitmap config", arrayListA0u, C44015KpD.A00);
        A08 = new C40942JYw("Resize to viewport", AbstractC16250gj.A1H(AbstractC22356AkH.A1b("on", boolA0K, C18N.A17("off", false))), C44022KpK.A00);
        A05 = new C40942JYw("Local thumbnail preview", AbstractC16250gj.A1H(AbstractC22356AkH.A1b("on", boolA0K, C18N.A17("off", false))), C44019KpH.A00);
        A07 = new C40942JYw("Progressive rendering", AbstractC16250gj.A1H(AbstractC22356AkH.A1b("on", boolA0K, C18N.A17("off", false))), C44021KpJ.A00);
        A06 = new C40942JYw("Placeholder color", AbstractC16250gj.A1H(C18O.A0y("Black", -16777216), C18N.A17("Dark Gray", -12303292), C18N.A17("Gray", -7829368), C18N.A17("Light Gray", -3355444), C18O.A0y("White", -1), C18O.A0y("Red", -65536), C18O.A0y("Green", -16711936), C18O.A0y("Blue", -16776961), C18N.A17("Yellow", -256), C18N.A17("Cyan", -16711681), C18N.A17("Magenta", -65281), C18N.A17("Transparent", 0)), C44020KpI.A00);
    }
}

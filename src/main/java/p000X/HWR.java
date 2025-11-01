package p000X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public final class HWR {
    public float A00;
    public int A01;
    public Resources A02;
    public Drawable A03;
    public Drawable A04;
    public Drawable A05;
    public Drawable A06;
    public Drawable A07;
    public Drawable A08;
    public InterfaceC84623wX A09;
    public InterfaceC84623wX A0A;
    public InterfaceC84623wX A0B;
    public InterfaceC84623wX A0C;
    public InterfaceC84623wX A0D;
    public C127185yz A0E;
    public List A0F;
    public static final InterfaceC84623wX A0H = InterfaceC84623wX.A02;
    public static final InterfaceC84623wX A0G = InterfaceC84623wX.A01;

    public HWR(Resources resources) {
        this.A02 = resources;
        A00(this);
    }

    public static void A00(HWR hwr) {
        hwr.A01 = MapboxConstants.ANIMATION_DURATION;
        hwr.A00 = 0.0f;
        hwr.A05 = null;
        InterfaceC84623wX interfaceC84623wX = A0H;
        hwr.A0B = interfaceC84623wX;
        hwr.A08 = null;
        hwr.A0D = interfaceC84623wX;
        hwr.A04 = null;
        hwr.A0A = interfaceC84623wX;
        hwr.A07 = null;
        hwr.A0C = interfaceC84623wX;
        hwr.A09 = A0G;
        hwr.A03 = null;
        hwr.A0F = null;
        hwr.A06 = null;
        hwr.A0E = null;
    }

    public HWS A01() {
        List list = this.A0F;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C0CO.A02(it.next());
            }
        }
        return new HWS(this);
    }
}

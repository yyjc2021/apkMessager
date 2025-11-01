package p000X;

import android.opengl.GLES20;
import android.opengl.Matrix;
import com.facebook.orca.R;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Deprecated;

/* renamed from: X.8D8 */
/* loaded from: classes5.dex */
public final class C8D8 extends AHC implements InterfaceC55715RnG, InterfaceC22338Ajz {
    public InterfaceC55907Rs9 A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;
    public final C8DA A04;
    public final C8D9 A05;
    public final Map A06;
    public final C8DC A07;
    public final boolean A08;
    public final boolean A09;
    public final float[] A0A;

    public C8D8(boolean z) {
        this.A08 = z;
        Integer num = C0RG.A00;
        C24750yX.A0G(num, 1);
        C8D9 c8d9 = new C8D9();
        c8d9.A01 = true;
        c8d9.A00 = num;
        this.A05 = c8d9;
        this.A06 = new HashMap();
        float[] fArr = new float[16];
        this.A0A = fArr;
        C8DA c8da = new C8DA(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f});
        this.A04 = c8da;
        this.A01 = true;
        this.A03 = true;
        this.A02 = true;
        this.A09 = true;
        Matrix.setIdentityM(fArr, 0);
        C8DB c8db = new C8DB(4);
        c8db.A00 = 5;
        c8db.A00(c8da, "aPosition");
        c8db.A00(new C8DA(new float[]{0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f}), "aTextureCoord");
        this.A07 = new C8DC(c8db);
    }

    @Override // p000X.InterfaceC22245AiP
    public Integer AtQ() {
        return C0RG.A00;
    }

    @Override // p000X.InterfaceC22245AiP
    public String B9p() {
        return AbstractC50862Ofx.A00(MapboxConstants.ANIMATION_DURATION_SHORT);
    }

    @Override // p000X.InterfaceC55715RnG
    public boolean BY5() {
        return this.A09;
    }

    @Override // p000X.InterfaceC22245AiP
    public boolean C24(C8DF c8df, long j) {
        int i;
        C24750yX.A0G(c8df, 0);
        C8D9 c8d9 = this.A05;
        if (c8d9.A01 != c8df.A04()) {
            if (!this.A08) {
                Map map = this.A06;
                Iterator itA0u = C18O.A0u(map);
                while (itA0u.hasNext()) {
                    ((C51047Oj9) itA0u.next()).A02();
                }
                map.clear();
            }
            c8d9.A01 = c8df.A04();
        }
        if (this.A01) {
            GLES20.glDisable(3042);
        }
        if (this.A03) {
            GLES20.glDisable(2929);
        }
        if (this.A02) {
            GLES20.glDisable(2884);
        }
        InterfaceC55907Rs9 interfaceC55907Rs9 = this.A00;
        if (interfaceC55907Rs9 == null) {
            throw AnonymousClass001.A0P("Called without a program factory");
        }
        Map map2 = this.A06;
        C51047Oj9 c51047Oj9AIx = (C51047Oj9) map2.get(c8d9);
        if (c51047Oj9AIx == null) {
            int i2 = R.raw.copy_vs;
            int iIntValue = c8d9.A00.intValue();
            if (iIntValue == 0) {
                i = R.raw.copy_fs;
            } else if (iIntValue == 1) {
                i = R.raw.copy_bgra_fs;
            } else {
                if (iIntValue != 2) {
                    throw AbstractC10760Rg.A04("Unknown format override ", "DEFAULT");
                }
                i = R.raw.copy_fs_nv12_gl3;
                i2 = R.raw.copy_vs_gl3;
            }
            c51047Oj9AIx = interfaceC55907Rs9.AIx(i2, i, c8d9.A01);
            map2.put(c8d9.clone(), c51047Oj9AIx);
        }
        C51046Oj8 c51046Oj8A01 = c51047Oj9AIx.A01();
        C24750yX.A0C(c51046Oj8A01);
        AbstractC165647oU.A13(c51046Oj8A01, c8df);
        c51046Oj8A01.A03("sTexture", c8df.A00());
        c51046Oj8A01.A01(this.A07);
        AbstractC56314S0i.A02("copyRenderer::onDrawFrame", new Object[0]);
        return true;
    }

    @Override // p000X.InterfaceC22245AiP
    public void CYc(InterfaceC55907Rs9 interfaceC55907Rs9) {
        C24750yX.A0G(interfaceC55907Rs9, 0);
        this.A00 = interfaceC55907Rs9;
    }

    @Override // p000X.InterfaceC22245AiP
    public void CYe() {
        this.A00 = null;
        Map map = this.A06;
        Iterator itA0u = C18O.A0u(map);
        while (itA0u.hasNext()) {
            ((C51047Oj9) itA0u.next()).A02();
        }
        map.clear();
    }

    @Override // p000X.InterfaceC22245AiP
    public void CwE(InterfaceC55818RqE interfaceC55818RqE) {
    }

    @Override // p000X.InterfaceC22245AiP
    @Deprecated(message = "")
    public boolean D8y() {
        return false;
    }

    @Override // p000X.InterfaceC22245AiP
    public boolean isEnabled() {
        return true;
    }

    public C8D8() {
        this(false);
    }
}

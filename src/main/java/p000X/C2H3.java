package p000X;

import android.graphics.Rect;
import com.facebook.privacy.e2ee.KeyPairVersion;
import com.facebook.yoga.YogaNodeJNIBase;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.2H3, reason: invalid class name */
/* loaded from: classes2.dex */
public class C2H3 implements InterfaceC44614KzY {
    public final C41681s6 A00;
    public final C29G A01;
    public final C2H2 A02;
    public final List A03;

    public C2H3(C41681s6 c41681s6, C29G c29g, C2H2 c2h2) {
        C24750yX.A0G(c41681s6, 1);
        this.A00 = c41681s6;
        this.A01 = c29g;
        this.A02 = c2h2;
        this.A03 = new ArrayList();
    }

    public final int A00() {
        return (int) Float.intBitsToFloat((int) (this.A02.A02 & KeyPairVersion.UINT32MAX));
    }

    public final int A01() {
        return (int) Float.intBitsToFloat((int) ((this.A02.A02 >> 32) & KeyPairVersion.UINT32MAX));
    }

    public final Rect A02() {
        C27O c27o;
        C27O c27o2;
        C27O c27o3;
        C27O c27o4;
        if ((A03().A06 & 33554432) != 0) {
            C29G c29gA03 = A03();
            C49R c49r = this.A02.A0M;
            C2H0 layoutDirection = c49r.getLayoutDirection();
            C24750yX.A0C(layoutDirection);
            boolean z = AbstractC49732Gz.A00(layoutDirection) == 1;
            int iA00 = 0;
            if (C29G.A01(c29gA03) && (c27o4 = c29gA03.A0F) != null) {
                iA00 = C27L.A00(C29K.A00(c27o4, AnonymousClass277.LEFT, z));
            }
            C29G c29gA032 = A03();
            int iA002 = 0;
            if (C29G.A01(c29gA032) && (c27o3 = c29gA032.A0F) != null) {
                iA002 = C27L.A00(c27o3.A01(AnonymousClass277.TOP));
            }
            C29G c29gA033 = A03();
            C2H0 layoutDirection2 = c49r.getLayoutDirection();
            C24750yX.A0C(layoutDirection2);
            boolean z2 = AbstractC49732Gz.A00(layoutDirection2) == 1;
            int iA003 = 0;
            if (C29G.A01(c29gA033) && (c27o2 = c29gA033.A0F) != null) {
                iA003 = C27L.A00(C29K.A00(c27o2, AnonymousClass277.RIGHT, z2));
            }
            C29G c29gA034 = A03();
            int iA004 = 0;
            if (C29G.A01(c29gA034) && (c27o = c29gA034.A0F) != null) {
                iA004 = C27L.A00(c27o.A01(AnonymousClass277.BOTTOM));
            }
            if (iA00 != 0 || iA002 != 0 || iA003 != 0 || iA004 != 0) {
                return new Rect(iA00, iA002, iA003, iA004);
            }
        }
        return null;
    }

    public C29G A03() {
        return this.A01;
    }

    public void A04() {
        C2H2 c2h2 = this.A02;
        c2h2.A04 = null;
        ((YogaNodeJNIBase) c2h2.A0M).mData = null;
        List list = this.A03;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ((C2H3) list.get(i)).A04();
        }
    }

    @Override // p000X.InterfaceC44614KzY
    public /* bridge */ /* synthetic */ InterfaceC44614KzY AeS(int i) {
        return (C2H3) this.A03.get(i);
    }

    @Override // p000X.InterfaceC44614KzY
    public int Aea() {
        return this.A03.size();
    }

    @Override // p000X.InterfaceC44614KzY
    public Object Avo() {
        return this.A02.A0C;
    }

    @Override // p000X.InterfaceC44614KzY
    public int B4A() {
        return C27L.A00(this.A02.A0M.getLayoutPadding(AnonymousClass277.BOTTOM));
    }

    @Override // p000X.InterfaceC44614KzY
    public int B4B() {
        return C27L.A00(this.A02.A0M.getLayoutPadding(AnonymousClass277.LEFT));
    }

    @Override // p000X.InterfaceC44614KzY
    public int B4C() {
        return C27L.A00(this.A02.A0M.getLayoutPadding(AnonymousClass277.RIGHT));
    }

    @Override // p000X.InterfaceC44614KzY
    public int B4E() {
        return C27L.A00(this.A02.A0M.getLayoutPadding(AnonymousClass277.TOP));
    }

    @Override // p000X.InterfaceC44614KzY
    public /* bridge */ /* synthetic */ AbstractC89014Dc B9f() {
        return null;
    }

    @Override // p000X.InterfaceC44614KzY
    public int BPA(int i) {
        float[] fArr = ((YogaNodeJNIBase) ((C2H3) this.A03.get(i)).A02.A0M).arr;
        return (int) (fArr != null ? fArr[3] : 0.0f);
    }

    @Override // p000X.InterfaceC44614KzY
    public int BPY(int i) {
        float[] fArr = ((YogaNodeJNIBase) ((C2H3) this.A03.get(i)).A02.A0M).arr;
        return (int) (fArr != null ? fArr[4] : 0.0f);
    }

    @Override // p000X.InterfaceC44614KzY
    public int getHeight() {
        float[] fArr = ((YogaNodeJNIBase) this.A02.A0M).arr;
        return (int) (fArr != null ? fArr[2] : 0.0f);
    }

    @Override // p000X.InterfaceC44614KzY
    public int getWidth() {
        float[] fArr = ((YogaNodeJNIBase) this.A02.A0M).arr;
        return (int) (fArr != null ? fArr[1] : 0.0f);
    }
}

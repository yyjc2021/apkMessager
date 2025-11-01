package p000X;

import android.content.Context;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.shapes.PathShape;
import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.litho.ComponentsSystrace;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.google.common.base.Objects;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;

/* renamed from: X.JaD */
/* loaded from: classes8.dex */
public final class C40983JaD {
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public Context A05;
    public Path A06;
    public Drawable A07;
    public Drawable A08;
    public CallerContext A09;
    public ContextChain A0A;
    public C7n7 A0B;
    public C1075753k A0C;
    public C53F A0D;
    public C0M4 A0E;
    public C0M4 A0F;
    public C0M4 A0G;
    public EnumC53502a0 A0H;
    public C53512a1 A0I;
    public C53612aB A0J;
    public C53892ad A0K;
    public C53872ab A0L;
    public boolean A0M;
    public boolean A0N;

    public static void A00(C1075753k c1075753k, C40983JaD c40983JaD, boolean z) {
        C53512a1 c53512a1 = c40983JaD.A0I;
        boolean z2 = true;
        if (c53512a1 != null) {
            int i = c40983JaD.A04;
            c40983JaD.A0G.get();
            if (i != C51182Of.A00(c53512a1)) {
                z2 = false;
            }
        }
        if (Objects.equal(c1075753k, c40983JaD.A0C) && z2) {
            return;
        }
        if (c40983JaD.A0B == null || c53512a1 == null) {
            c40983JaD.A02();
            return;
        }
        c40983JaD.A0C = c1075753k;
        C42426K7c c42426K7c = new C42426K7c(c40983JaD, z);
        C1075053c.A01().ATM(null, c40983JaD.A0A, null, c40983JaD.A0B, c40983JaD.A0C, null, c42426K7c, c40983JaD.A09);
        C7n7 c7n7 = c40983JaD.A0B;
        c7n7.AsU().C8u(c7n7);
    }

    public InterfaceC162197iL A01(int i) {
        Uri uriA03;
        C53512a1 c53512a1 = this.A0I;
        if (c53512a1 != null) {
            Context context = this.A05;
            if (i <= 0) {
                i = C0CS.A00(context, 50.0f);
            }
            uriA03 = ((C51182Of) this.A0G.get()).A03(c53512a1, i, i);
        } else {
            uriA03 = null;
        }
        return AbstractC36436HSr.A0T(uriA03);
    }

    @NeverInline
    public void A02() {
        this.A0C = null;
        if (this.A0B != null) {
            C1075053c.A01().Cmt(this.A0B);
            C7n7 c7n7 = this.A0B;
            c7n7.AsU().C8z(c7n7);
            this.A0B.Cz1();
        }
        C53872ab c53872ab = this.A0L;
        if (c53872ab != null) {
            c53872ab.A01();
        }
    }

    public void A03() {
        Path path = this.A06;
        if (path != null && (this.A00 > 0.0f || this.A0M)) {
            throw AnonymousClass001.A0L(C18M.A00(843));
        }
        if (this.A0L == null) {
            C53872ab c53872ab = new C53872ab();
            this.A0L = c53872ab;
            AbstractC36436HSr.A0w(this.A05, c53872ab.A07, C01872._name_removed__res_0x7f1800e6);
            C53872ab c53872ab2 = this.A0L;
            c53872ab2.A07.setTextSize(C0CS.A05(r3.getResources(), C01882._name_removed__res_0x7f1900c6));
            C53872ab.A00(c53872ab2);
            C53872ab c53872ab3 = this.A0L;
            c53872ab3.A01 = path;
            c53872ab3.invalidateSelf();
        }
        C37110Hih c37110Hih = new C37110Hih();
        int i = this.A02;
        c37110Hih.A03 = true;
        c37110Hih.A01 = i;
        Context context = this.A05;
        int iA00 = this.A03;
        if (iA00 <= 0) {
            iA00 = C0CS.A00(context, 50.0f);
        }
        C53G c53gA0E = AbstractC165607oQ.A0E();
        if (path != null) {
            float f = iA00;
            PathShape pathShape = new PathShape(path, f, f);
            C42432K7i c42432K7i = new C42432K7i();
            c42432K7i.A00 = pathShape;
            c53gA0E.A0G = c42432K7i;
            c37110Hih.A02 = path;
            c37110Hih.invalidateSelf();
        } else {
            float f2 = this.A00;
            if (f2 > 0.0f) {
                AbstractC165607oQ.A1J(c53gA0E, f2);
                c37110Hih.A05 = true;
                c37110Hih.A00 = f2;
            } else if (this.A0M) {
                ((HTF) c53gA0E).A05 = C53V.A06;
                c37110Hih.A04 = true;
            }
        }
        c53gA0E.A07(c37110Hih);
        c53gA0E.A05(this.A0L);
        this.A0D = AbstractC22352AkD.A0G(c53gA0E);
        C7n7 c7n7 = (C7n7) C1075053c.A01().AK9(null);
        this.A0B = c7n7;
        ArrayList arrayListA0u = AnonymousClass001.A0u(5);
        arrayListA0u.add(c37110Hih);
        c7n7.D0F(iA00, iA00);
        arrayListA0u.add(c7n7);
        Drawable drawable = this.A07;
        if (drawable != null) {
            arrayListA0u.add(drawable);
        }
        arrayListA0u.add(this.A0K);
        this.A08 = new LayerDrawable((Drawable[]) arrayListA0u.toArray(new Drawable[arrayListA0u.size()]));
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A04() {
        InterfaceC76023eN interfaceC76023eN;
        C53872ab c53872ab;
        C53512a1 c53512a1;
        C7n7 c7n7;
        if (this.A0N) {
            this.A0N = false;
            AbstractC93744aC.A17(this.A05);
            ComponentsSystrace.A01("UserTileFrescoController:updateDrawable");
            EnumC53502a0 enumC53502a0 = this.A0H;
            C53512a1 c53512a12 = this.A0I;
            this.A0H = c53512a12 != null ? c53512a12.A04 : null;
            EnumC51172Oe enumC51172Oe = c53512a12 != null ? c53512a12.A06 : EnumC51172Oe.A0T;
            C53612aB c53612aB = C53612aB.A0C;
            C53622aC c53622aC = new C53622aC();
            c53622aC.A01(this.A0J);
            c53622aC.A00 = this.A01;
            C53612aB c53612aB2 = new C53612aB(c53622aC);
            ComponentsSystrace.A01("updateBadgeDrawable");
            this.A0F.get();
            Context context = this.A05;
            C53882ac.A00(context, enumC51172Oe, c53612aB2, this.A0K);
            ComponentsSystrace.A00();
            if (this.A0H != EnumC53502a0.SMS_CONTACT || (c53872ab = this.A0L) == null || (c53512a1 = this.A0I) == null) {
                ComponentsSystrace.A01("updateUserTile");
                if (c53512a12 == null || (interfaceC76023eN = c53512a12.A05) == null) {
                    A00(C1075053c.A03().A03(context.getResources(), null, this.A0A, null, this.A0D, A01(this.A03), this.A09, false), this, true);
                } else {
                    C1E6.A0C(this.A0E, KJX.A01(this, 31), interfaceC76023eN.ATr(c53512a12.A02.f3830id));
                }
                ComponentsSystrace.A00();
            } else {
                String str = c53512a1.A07;
                if (c53872ab.A03 != null) {
                    boolean z = Objects.equal(c53872ab.A04, str);
                    int i = this.A04;
                    this.A0G.get();
                    boolean zA1P = AnonymousClass001.A1P(i, C51182Of.A00(c53512a1));
                    if (enumC53502a0 != this.A0H || !z || !zA1P || (c7n7 = this.A0B) == null || !c7n7.BRS()) {
                    }
                }
            }
            ComponentsSystrace.A00();
        }
    }
}

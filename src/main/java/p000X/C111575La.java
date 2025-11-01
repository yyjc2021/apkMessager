package p000X;

import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.Map;

/* renamed from: X.5La, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C111575La implements InterfaceC164557mN {
    public final InterfaceC164557mN A00;
    public final C1077954h A01;
    public final C5LS A02;
    public final C5LT A03;
    public final InterfaceC90164Io A04;

    public C111575La(InterfaceC164557mN interfaceC164557mN, C1077954h c1077954h, C5LS c5ls, C5LT c5lt) {
        C24750yX.A0G(c5lt, 2);
        C24750yX.A0G(c1077954h, 3);
        C24750yX.A0G(c5ls, 4);
        this.A00 = interfaceC164557mN;
        this.A03 = c5lt;
        this.A01 = c1077954h;
        this.A02 = c5ls;
        this.A04 = C1CO.A08();
    }

    @Override // p000X.InterfaceC164557mN
    public Drawable AK9(String str) {
        return this.A00.AK9(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x013b  */
    @Override // p000X.InterfaceC164557mN
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean ATM(Rect rect, ContextChain contextChain, InterfaceC44428KwW interfaceC44428KwW, C7n7 c7n7, C1075753k c1075753k, InterfaceC164837mq interfaceC164837mq, InterfaceC60151UAv interfaceC60151UAv, Object obj) {
        C1075753k c1075753k2;
        Map mapAnh;
        Object obj2;
        C24750yX.A0G(c7n7, 0);
        C24750yX.A0G(c1075753k, 1);
        Object objA01 = ((MobileConfigUnsafeContext) this.A04).Ac4(36313016481946008L) ? C1077954h.A01(contextChain, obj) : C1077954h.A00(contextChain, obj);
        C5LT c5lt = this.A03;
        C0M4 c0m4 = c5lt.A00;
        if (((AbstractC90794Lp) c0m4.get()).A0R() && !AbstractC93734aB.A0S(c0m4).A0T()) {
            CallerContext callerContext = objA01 instanceof CallerContext ? (CallerContext) objA01 : null;
            InterfaceC162197iL interfaceC162197iL = c1075753k.A04;
            Object objAng = c7n7.Ang();
            if (objAng == null) {
                objAng = new C157097Xy();
                c7n7.Cyw(objAng);
            }
            C157097Xy c157097Xy = (C157097Xy) objAng;
            if ((interfaceC162197iL instanceof InterfaceC1077253z) && (mapAnh = ((InterfaceC165267ne) interfaceC162197iL).Anh()) != null && (obj2 = mapAnh.get("DIALTONE_FEATURE_TAG")) != null) {
                c157097Xy.A01 = obj2.toString();
            }
            if (callerContext != null) {
                String str = callerContext.A04;
                if (str == null) {
                    str = XplatRemoteAsset.UNKNOWN;
                }
                c157097Xy.A01 = str;
            }
            InterfaceC162197iL interfaceC162197iLA0D = AbstractC93734aB.A0S(c0m4).A0D(interfaceC162197iL);
            C24750yX.A0C(interfaceC162197iLA0D);
            Uri uriA00 = C54U.A03.A00(interfaceC162197iLA0D);
            if (!((C54U) c5lt.A01.get()).A00(uriA00, callerContext, c157097Xy.A00, c157097Xy.A01) && C5LT.A00(uriA00, callerContext, c7n7, c157097Xy, c5lt, interfaceC162197iL, c0m4)) {
                return true;
            }
        }
        AbstractC90794Lp abstractC90794Lp = (AbstractC90794Lp) C272118f.A01(98397);
        if (abstractC90794Lp.A0P() || abstractC90794Lp.A0R()) {
            InterfaceC162197iL interfaceC162197iL2 = c1075753k.A04;
            InterfaceC162197iL interfaceC162197iLA0D2 = abstractC90794Lp.A0D(interfaceC162197iL2);
            if (C24750yX.areEqual(interfaceC162197iLA0D2, interfaceC162197iL2)) {
                c1075753k2 = c1075753k;
            } else {
                Resources resources = c1075753k.A00;
                C24750yX.A0F(interfaceC162197iLA0D2);
                c1075753k2 = new C1075753k(resources, c1075753k.A01, null, c1075753k.A03, interfaceC162197iLA0D2, c1075753k.A05, c1075753k.A06, c1075753k.A07);
            }
        }
        C2CD c2cd = c1075753k.A05;
        if (this.A02.A00(objA01 instanceof CallerContext ? (CallerContext) objA01 : null) && c2cd != null) {
            C2F8 c2f8A02 = C2F8.A02(c2cd);
            c2f8A02.A0A = EnumC49252Fb.DYNAMIC;
            c2f8A02.A0G = "logged_out_disk_cache_config_id";
            c1075753k2 = new C1075753k(c1075753k.A00, c1075753k.A01, null, c1075753k.A03, c1075753k.A04, c2f8A02.A04(), c1075753k.A06, c1075753k.A07);
        }
        return this.A00.ATM(rect, contextChain, interfaceC44428KwW, c7n7, c1075753k2, interfaceC164837mq, interfaceC60151UAv, objA01);
    }

    @Override // p000X.InterfaceC164557mN
    public void Cmo(C7n7 c7n7) {
        C24750yX.A0G(c7n7, 0);
        this.A00.Cmo(c7n7);
    }

    @Override // p000X.InterfaceC164557mN
    public void Cmq(C7n7 c7n7) {
        C24750yX.A0G(c7n7, 0);
        this.A00.Cmq(c7n7);
    }

    @Override // p000X.InterfaceC164557mN
    public void Cmt(C7n7 c7n7) {
        C24750yX.A0G(c7n7, 0);
        this.A00.Cmt(c7n7);
    }
}

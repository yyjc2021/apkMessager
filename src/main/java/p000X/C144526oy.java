package p000X;

import android.os.Bundle;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.litho.sections.p019fb.fragment.LoggingConfiguration;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;

/* renamed from: X.6oy */
/* loaded from: classes4.dex */
public final class C144526oy implements InterfaceC22063Aez {
    public ViewGroup A00;
    public IFG A01;
    public LithoView A02;
    public InterfaceC880948m A03;
    public boolean A04;
    public final FbUserSession A05;
    public final C62082rd A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C41681s6 A09;
    public final ThreadKey A0A;
    public final C4N1 A0B;
    public final C144546p0 A0C;
    public final C143856ns A0D;
    public final C0K4 A0E;
    public final C2YN A0F;

    public C144526oy(FbUserSession fbUserSession, C62082rd c62082rd, C41681s6 c41681s6, ThreadKey threadKey, C4N1 c4n1, C143856ns c143856ns, C2YN c2yn) {
        C24750yX.A0G(c41681s6, 1);
        C24750yX.A0G(c143856ns, 2);
        this.A09 = c41681s6;
        this.A0D = c143856ns;
        this.A06 = c62082rd;
        this.A0B = c4n1;
        this.A0F = c2yn;
        this.A0A = threadKey;
        this.A05 = fbUserSession;
        this.A04 = true;
        this.A08 = C273318u.A00(49372);
        this.A07 = C273318u.A00(49379);
        C144536oz c144536ozA0D = ((C186188pa) new C271918d(167).get()).A0D(fbUserSession, threadKey.A0z());
        C24750yX.A0D(Bundle.EMPTY);
        this.A0C = new C144546p0(c2yn, c144536ozA0D.A02().A01);
        this.A0E = AnonymousClass016.A01(new C186628qL(this, 15));
    }

    @Override // p000X.InterfaceC22063Aez
    public void A86() {
        if (this.A04) {
            C02M.A05("ThreadViewBannerCreator.createView", 1154336867);
            try {
                C0M4 c0m4 = this.A08.A00;
                C145216qE c145216qE = (C145216qE) c0m4.get();
                C62082rd c62082rd = this.A06;
                C41681s6 c41681s6 = this.A09;
                c145216qE.A03(c41681s6.A0C, c62082rd, c41681s6, LoggingConfiguration.A00("ThreadViewBannerCreator").A00(), this.A0B);
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                if (mobileConfigUnsafeContext.Ac4(36323255682027634L) || mobileConfigUnsafeContext.Ac4(36320678704530143L)) {
                    C0M4 c0m42 = this.A07.A00;
                    ((C145626r0) c0m42.get()).A00 = true;
                    ((C145246qI) ((C145216qE) c0m4.get()).A00.get()).A07 = (C145626r0) c0m42.get();
                }
                LithoView lithoViewA00 = ((C145216qE) c0m4.get()).A00(new InterfaceC163847l9() { // from class: X.7yy
                    @Override // p000X.InterfaceC163847l9
                    public /* bridge */ /* synthetic */ C1GB Cpl(C41681s6 c41681s62, Object obj) {
                        Object next;
                        C1GB c1gbA00;
                        C171257z1 c171257z1 = (C171257z1) obj;
                        C24750yX.A0G(c41681s62, 0);
                        C24750yX.A0G(c171257z1, 1);
                        C144526oy c144526oy = this.A00;
                        C143856ns c143856ns = c144526oy.A0D;
                        ImmutableList immutableList = c171257z1.A00;
                        C24750yX.A0C(immutableList);
                        Iterator<E> it = immutableList.iterator();
                        if (it.hasNext()) {
                            next = it.next();
                            if (it.hasNext()) {
                                C143846nr c143846nr = c143856ns.A00;
                                int iA00 = c143846nr.A00((InterfaceC161587hM) next);
                                do {
                                    Object next2 = it.next();
                                    int iA002 = c143846nr.A00((InterfaceC161587hM) next2);
                                    if (iA00 > iA002) {
                                        next = next2;
                                        iA00 = iA002;
                                    }
                                } while (it.hasNext());
                            }
                        } else {
                            next = null;
                        }
                        C144546p0 c144546p0 = c144526oy.A0C;
                        IFG ifg = c144526oy.A01;
                        if (next == null || (c1gbA00 = C2YR.A00(c41681s62, c144546p0.A00, next, ifg)) == null) {
                            c144546p0.A01.A00(EnumC171237yz.A02);
                            return C26D.A01(c41681s62, null, 0).A00;
                        }
                        c144546p0.A01.A00(EnumC171237yz.A03);
                        return c1gbA00;
                    }

                    @Override // p000X.InterfaceC163847l9
                    public C1GB Cq0(C41681s6 c41681s62) {
                        C24750yX.A0G(c41681s62, 0);
                        this.A00.A0C.A01.A00(EnumC171237yz.A02);
                        return C26D.A01(c41681s62, null, 0).A00;
                    }
                });
                this.A02 = lithoViewA00;
                ViewGroup.LayoutParams layoutParams = lithoViewA00.getLayoutParams();
                lithoViewA00.setLayoutParams(new ViewGroup.LayoutParams(-1, layoutParams != null ? layoutParams.height : -2));
                C02M.A00(-1290486823);
                ViewGroup viewGroup = this.A00;
                if (viewGroup != null) {
                    viewGroup.addView(this.A02, 0);
                }
            } catch (Throwable th) {
                C02M.A00(1956474019);
                throw th;
            }
        }
        if (this.A04 && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313287069146107L) && this.A03 == null) {
            this.A03 = AbstractC42681u7.A02(null, null, new C36563HYq(this, null, 16), AbstractC93754aD.A10(), 3);
        }
    }
}

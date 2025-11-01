package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.viewonce.nux.ViewOnceMessageViewedEducationFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* renamed from: X.7t8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C167777t8 implements InterfaceC22181AhA {
    public long A00;
    public final long A01;
    public final Context A02;
    public final FbUserSession A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final ThreadKey A09;
    public final InterfaceC22031AeT A0A;
    public final C4H5 A0B;
    public final InterfaceC22290AjA A0C;
    public final InterfaceC90084Ig A0D;
    public final Integer A0E;
    public final Function1 A0F;

    public C167777t8(Context context, FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC22031AeT interfaceC22031AeT, C4H5 c4h5, InterfaceC22290AjA interfaceC22290AjA, InterfaceC90084Ig interfaceC90084Ig, Integer num, Function1 function1) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(c4h5, 2);
        C24750yX.A0G(fbUserSession, 3);
        C24750yX.A0G(interfaceC90084Ig, 4);
        C24750yX.A0G(threadKey, 5);
        C24750yX.A0G(interfaceC22290AjA, 6);
        C24750yX.A0G(num, 7);
        this.A02 = context;
        this.A0B = c4h5;
        this.A03 = fbUserSession;
        this.A0D = interfaceC90084Ig;
        this.A09 = threadKey;
        this.A0C = interfaceC22290AjA;
        this.A0E = num;
        this.A0A = interfaceC22031AeT;
        this.A0F = function1;
        this.A06 = C273518x.A00(131141);
        C273418w c273418wA00 = C273518x.A00(68538);
        this.A05 = c273418wA00;
        this.A08 = C273318u.A00(66089);
        this.A07 = C273518x.A00(69337);
        this.A04 = C273518x.A00(67762);
        c273418wA00.A00.get();
        this.A01 = Math.max(((MobileConfigUnsafeContext) C1CO.A03()).AxI(72620896180306141L), 100L);
    }

    @Override // p000X.InterfaceC22181AhA
    public int AX0(InterfaceC21908AcS interfaceC21908AcS) {
        return 2132017776;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0016  */
    @Override // p000X.InterfaceC22181AhA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean BVO(InterfaceC21908AcS interfaceC21908AcS) {
        boolean z;
        boolean z2;
        Fragment fragmentA0a;
        InterfaceC164647mX interfaceC164647mXA0f = AbstractC165617oR.A0f(interfaceC21908AcS, 0);
        if (interfaceC164647mXA0f instanceof C5WZ) {
            z = ((C5WZ) interfaceC164647mXA0f).A01.isEmpty() ? false : true;
        }
        if (interfaceC164647mXA0f instanceof C113945We) {
            z2 = AbstractC165607oQ.A1a(((C113945We) interfaceC164647mXA0f).A00.A00()) ? false : true;
        }
        C0X0 c0x0BjJ = this.A0D.BjJ();
        return (c0x0BjJ == null || (fragmentA0a = c0x0BjJ.A0a("media_view_fragment_e2ee")) == null || !fragmentA0a.isAdded()) && (z || z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ed A[PHI: r9
      0x00ed: PHI (r9v4 boolean) = (r9v2 boolean), (r9v6 boolean) binds: [B:41:0x00e7, B:23:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0185  */
    @Override // p000X.InterfaceC22181AhA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Bud(Context context, View view, InterfaceC21908AcS interfaceC21908AcS) {
        boolean z;
        C7MC c7mc;
        ImmutableList immutableList;
        Photo photoA08;
        int i;
        Function1 function1;
        ImmutableList immutableList2;
        String str;
        AbstractC93764aE.A13(context, view, interfaceC21908AcS);
        InterfaceC90084Ig interfaceC90084Ig = this.A0D;
        C0X0 c0x0BjJ = interfaceC90084Ig.BjJ();
        if (c0x0BjJ != null) {
            InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
            boolean z2 = interfaceC164647mX instanceof C5WZ;
            if ((z2 && !((C5WZ) interfaceC164647mX).A01.isEmpty()) || (interfaceC164647mX instanceof C113945We) || (interfaceC164647mX instanceof C6BU)) {
                if (AbstractC174078Aw.A00(interfaceC164647mX) && !(interfaceC164647mX instanceof C6BU)) {
                    boolean z3 = ((AbstractC187088rA) interfaceC164647mX).A0F;
                    C143026mR c143026mR = (C143026mR) interfaceC164647mX.B09(C1296468p.A00);
                    boolean zA1V = c143026mR != null ? AbstractC165627oS.A1V(c143026mR.A01 ? 1 : 0) : false;
                    if (z3) {
                        if (zA1V) {
                            zA1V = true;
                            if (C18N.A1X(C273418w.A09(this.A07), 36323023756545793L)) {
                                str = "click_unseen_view_once_media";
                            }
                            PrivacyContext privacyContextNewPrivacyContextWithTransportKeyNative = PrivacyContextCoding.newPrivacyContextWithTransportKeyNative(null, "AdvancedCrypto");
                            C24750yX.A0C(privacyContextNewPrivacyContextWithTransportKeyNative);
                            D29.A00(privacyContextNewPrivacyContextWithTransportKeyNative, AbstractC22351AkC.A00(650), AbstractC22351AkC.A00(197), str);
                            if (!zA1V) {
                                if (z3) {
                                    return;
                                }
                                if (C18N.A1X(C273418w.A09(((C28504Dbu) ((E99) C273418w.A0D(this.A08))).A01), 36323023755628281L)) {
                                    CHG chg = MigBottomSheetDialogFragment.A00;
                                    Boolean boolValueOf = Boolean.valueOf(z2);
                                    Bundle bundleA0G = C18N.A0G();
                                    if (boolValueOf != null) {
                                        bundleA0G.putBoolean(AbstractC22351AkC.A00(106), z2);
                                    }
                                    ViewOnceMessageViewedEducationFragment viewOnceMessageViewedEducationFragment = new ViewOnceMessageViewedEducationFragment();
                                    viewOnceMessageViewedEducationFragment.setArguments(bundleA0G);
                                    viewOnceMessageViewedEducationFragment.A0x(c0x0BjJ, "ViewOnceMessageViewedEducationFragment");
                                }
                                Context context2 = this.A02;
                                if (C18N.A1X(C273418w.A09(this.A07), 36323023756349182L)) {
                                    AbstractC165607oQ.A1G(context2, C18N.A0t(context2, z2 ? 2132035300 : 2132035306), 0);
                                    return;
                                }
                                return;
                            }
                        }
                        zA1V = false;
                        str = "click_sent_view_once_media";
                        PrivacyContext privacyContextNewPrivacyContextWithTransportKeyNative2 = PrivacyContextCoding.newPrivacyContextWithTransportKeyNative(null, "AdvancedCrypto");
                        C24750yX.A0C(privacyContextNewPrivacyContextWithTransportKeyNative2);
                        D29.A00(privacyContextNewPrivacyContextWithTransportKeyNative2, AbstractC22351AkC.A00(650), AbstractC22351AkC.A00(197), str);
                        if (!zA1V) {
                        }
                    } else {
                        if (!zA1V) {
                            str = "click_seen_view_once_media";
                        }
                        PrivacyContext privacyContextNewPrivacyContextWithTransportKeyNative22 = PrivacyContextCoding.newPrivacyContextWithTransportKeyNative(null, "AdvancedCrypto");
                        C24750yX.A0C(privacyContextNewPrivacyContextWithTransportKeyNative22);
                        D29.A00(privacyContextNewPrivacyContextWithTransportKeyNative22, AbstractC22351AkC.A00(650), AbstractC22351AkC.A00(197), str);
                        if (!zA1V) {
                        }
                    }
                }
                C0X0 c0x0BjJ2 = interfaceC90084Ig.BjJ();
                if (c0x0BjJ2 != null) {
                    boolean zA00 = AbstractC174078Aw.A00(interfaceC164647mX);
                    C5WZ c5wz = z2 ? (C5WZ) interfaceC164647mX : null;
                    if (c5wz == null || (immutableList2 = c5wz.A01) == null || !AbstractC165607oQ.A1b(immutableList2)) {
                        if (interfaceC164647mX instanceof C113945We) {
                            z = ((C113945We) interfaceC164647mX).A00.A0M;
                        } else if (!(interfaceC164647mX instanceof C6BU) || (c7mc = (C7MC) interfaceC164647mX) == null || (immutableList = c7mc.A00) == null || !AbstractC165607oQ.A1b(immutableList) || (photoA08 = ((C5WZ) immutableList.get(0)).A08()) == null) {
                            z = false;
                        }
                        if (z2 || !(view.getTag() instanceof Photo)) {
                            i = 0;
                        } else {
                            C24750yX.A0K(interfaceC164647mX, AbstractC93724aA.A00(188));
                            Object tag = view.getTag();
                            C24750yX.A0K(tag, "null cannot be cast to non-null type com.facebook.xapp.messaging.threadview.model.photo.Photo");
                            Photo photo = (Photo) tag;
                            Iterator<E> it = ((C5WZ) interfaceC164647mX).A01.iterator();
                            i = 0;
                            while (it.hasNext()) {
                                int i2 = i + 1;
                                if (AbstractC18140lj.A0c(photo.A0D, ((Photo) it.next()).A0D, true)) {
                                    break;
                                } else {
                                    i = i2;
                                }
                            }
                            i = 0;
                        }
                        ACF acf = new ACF(this, 0);
                        ACG acg = new ACG(this);
                        C21094A8b c21094A8b = new C21094A8b(acf, 0);
                        C21094A8b c21094A8b2 = new C21094A8b(acg, 1);
                        if (zA00 && (function1 = this.A0F) != null) {
                            function1.invoke(interfaceC164647mX);
                        }
                        LiveData liveDataAU8 = ((E9N) C272118f.A01(65894)).AU8(this.A03, this.A09);
                        liveDataAU8.observeForever(new C21097A8e(c0x0BjJ2, liveDataAU8, this, c21094A8b, c21094A8b2, interfaceC164647mX, interfaceC21908AcS, i, zA00, z));
                    }
                    photoA08 = AbstractC187088rA.A03(interfaceC164647mX, 0);
                    z = photoA08.A0I;
                    if (z2) {
                        i = 0;
                    }
                    ACF acf2 = new ACF(this, 0);
                    ACG acg2 = new ACG(this);
                    C21094A8b c21094A8b3 = new C21094A8b(acf2, 0);
                    C21094A8b c21094A8b22 = new C21094A8b(acg2, 1);
                    if (zA00) {
                        function1.invoke(interfaceC164647mX);
                    }
                    LiveData liveDataAU82 = ((E9N) C272118f.A01(65894)).AU8(this.A03, this.A09);
                    liveDataAU82.observeForever(new C21097A8e(c0x0BjJ2, liveDataAU82, this, c21094A8b3, c21094A8b22, interfaceC164647mX, interfaceC21908AcS, i, zA00, z));
                }
            }
        }
    }
}

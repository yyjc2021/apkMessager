package p000X;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.view.animation.LinearInterpolator;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.nativepagereply.plugins.filters.inboxlifecycle.InboxFilterStatusBroadcastListenerImplementation;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.widget.FacebookProgressCircleView;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.AGg */
/* loaded from: classes5.dex */
public final class C21300AGg implements InterfaceC09450Kv {

    /* renamed from: $t */
    public final int f806$t;
    public final Object A00;

    @NeverInline
    public C21300AGg(Object obj, int i) {
        this.f806$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:179:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x01e4  */
    @Override // p000X.InterfaceC09450Kv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void CO9(Context context, Intent intent, C0NL c0nl) {
        int iA00;
        int i;
        AbstractC186988qx abstractC186988qx;
        CallModel callModelA01;
        String str;
        FacebookProgressCircleView facebookProgressCircleView;
        FacebookProgressCircleView facebookProgressCircleView2;
        switch (this.f806$t) {
            case 0:
                iA00 = C0D8.A00(-1783364200);
                InboxFilterStatusBroadcastListenerImplementation inboxFilterStatusBroadcastListenerImplementation = (InboxFilterStatusBroadcastListenerImplementation) this.A00;
                inboxFilterStatusBroadcastListenerImplementation.A03.AEV(((C35331fn) C273418w.A0D(inboxFilterStatusBroadcastListenerImplementation.A02)).A00);
                i = 2071786513;
                C0D8.A01(i, iA00);
                return;
            case 1:
                iA00 = C18P.A04(intent, -291091082);
                String stringExtra = intent.getStringExtra("effect_id");
                String stringExtra2 = intent.getStringExtra("crypto_hash");
                if (stringExtra != null && stringExtra2 != null) {
                    C1917591s c1917591s = (C1917591s) this.A00;
                    C80113nm c80113nmA00 = AbstractC79973nY.A00();
                    if (c80113nmA00 != null && (abstractC186988qx = AbstractC165607oQ.A0u(c80113nmA00).A00) != null && (callModelA01 = C8QN.A01(abstractC186988qx)) != null && C8R2.A0K(callModelA01)) {
                        C8BV c8bv = (C8BV) C273418w.A0D(c1917591s.A07);
                        Integer num = C0RG.A00;
                        FbUserSession fbUserSession = c1917591s.A04;
                        if (c8bv.A01(fbUserSession, num)) {
                            C133746Pz c133746Pz = (C133746Pz) C273418w.A0D(c1917591s.A09);
                            C152387Av c152387Av = new C152387Av(2132032468);
                            c152387Av.A00 = 48;
                            c133746Pz.A01(c152387Av);
                            c1917591s.A01 = stringExtra;
                            A14.A00(fbUserSession, new AAZ(c1917591s, stringExtra2), (A14) C273418w.A0D(c1917591s.A05), null, stringExtra, stringExtra2, false);
                        }
                    }
                }
                i = -277304723;
                C0D8.A01(i, iA00);
                return;
            case 2:
                iA00 = C18P.A04(intent, -137753231);
                C197929Vo c197929Vo = (C197929Vo) this.A00;
                if (C197929Vo.A00(intent, c197929Vo)) {
                    double doubleExtra = intent.getDoubleExtra(MDo.__redex_internal_original_name, 0.0d);
                    FacebookProgressCircleView facebookProgressCircleView3 = c197929Vo.A04;
                    str = "progressCircleView";
                    if (facebookProgressCircleView3 != null) {
                        if (facebookProgressCircleView3.getVisibility() == 0) {
                            facebookProgressCircleView = c197929Vo.A04;
                            if (facebookProgressCircleView != null) {
                                facebookProgressCircleView.setProgress(doubleExtra * 50.0d);
                            }
                        } else {
                            FacebookProgressCircleView facebookProgressCircleView4 = c197929Vo.A04;
                            if (facebookProgressCircleView4 != null) {
                                facebookProgressCircleView4.setVisibility(0);
                                facebookProgressCircleView = c197929Vo.A04;
                                if (facebookProgressCircleView != null) {
                                }
                            }
                        }
                        C0D8.A01(i, iA00);
                        return;
                    }
                }
                i = -789429094;
                C0D8.A01(i, iA00);
                return;
            case 3:
                iA00 = C18P.A04(intent, -1835199941);
                C197929Vo c197929Vo2 = (C197929Vo) this.A00;
                if (C197929Vo.A00(intent, c197929Vo2)) {
                    double doubleExtra2 = intent.getDoubleExtra(MDo.__redex_internal_original_name, 0.0d);
                    FacebookProgressCircleView facebookProgressCircleView5 = c197929Vo2.A04;
                    str = "progressCircleView";
                    if (facebookProgressCircleView5 != null) {
                        if (facebookProgressCircleView5.getVisibility() != 0) {
                            FacebookProgressCircleView facebookProgressCircleView6 = c197929Vo2.A04;
                            if (facebookProgressCircleView6 != null) {
                                facebookProgressCircleView6.setVisibility(0);
                                if (doubleExtra2 >= 0.05d) {
                                }
                            }
                        } else if (doubleExtra2 >= 0.05d) {
                            if (doubleExtra2 >= 1.0d) {
                                C4EB c4eb = c197929Vo2.A00;
                                if (c4eb != null) {
                                    c4eb.DGl();
                                }
                                if (c197929Vo2.A05 == null) {
                                    c197929Vo2.A05 = AbstractC93754aD.A0z(c197929Vo2.A02).schedule(new AQX(c197929Vo2), 500L, TimeUnit.MILLISECONDS);
                                }
                            }
                            facebookProgressCircleView2 = c197929Vo2.A04;
                            if (facebookProgressCircleView2 != null) {
                                facebookProgressCircleView2.setProgress((doubleExtra2 * 50.0d) + 50.0d);
                            }
                        } else {
                            FacebookProgressCircleView facebookProgressCircleView7 = c197929Vo2.A04;
                            if (facebookProgressCircleView7 != null) {
                                facebookProgressCircleView7.setProgress(5L);
                                if (doubleExtra2 >= 1.0d) {
                                }
                                facebookProgressCircleView2 = c197929Vo2.A04;
                                if (facebookProgressCircleView2 != null) {
                                }
                            }
                        }
                        C0D8.A01(i, iA00);
                        return;
                    }
                }
                i = -1805063065;
                C0D8.A01(i, iA00);
                return;
            case 4:
                iA00 = C0D8.A00(-739163876);
                C24750yX.A0G(intent, 1);
                String stringExtra3 = intent.getStringExtra("image_url");
                if (stringExtra3 != null) {
                    C96B c96b = (C96B) this.A00;
                    if (c96b.A00 != null && C24750yX.areEqual(C18O.A0w(stringExtra3, "?", 0).get(0), C18O.A0w(String.valueOf(c96b.A00), "?", 0).get(0))) {
                        c96b.A03 = true;
                        C96B.A00(c96b);
                    }
                }
                i = -573516958;
                C0D8.A01(i, iA00);
                return;
            case 5:
                iA00 = C0D8.A00(2076139071);
                C24750yX.A0G(intent, 1);
                boolean booleanExtra = intent.getBooleanExtra("state", false);
                AtomicBoolean atomicBoolean = C131746Ic.A00().A00;
                if (booleanExtra) {
                    atomicBoolean.set(true);
                    C188368uN c188368uN = (C188368uN) ((C188928vJ) this.A00).A02.get();
                    if (c188368uN != null) {
                        EnumC105054wK enumC105054wK = EnumC105054wK.A1A;
                        C4GG c4ggA0e = C18N.A0e(((C131276Fw) C273418w.A0D(c188368uN.A0N)).A0B());
                        while (c4ggA0e.hasNext()) {
                            C167327sI c167327sIA04 = ((C167227rv) c4ggA0e.next()).A04();
                            if (c167327sIA04 != null && c167327sIA04.A1U() && c167327sIA04.B6L().A00()) {
                                c167327sIA04.Cgd(enumC105054wK);
                            }
                        }
                    }
                } else {
                    atomicBoolean.set(false);
                }
                i = 1818213403;
                C0D8.A01(i, iA00);
                return;
            case 6:
                iA00 = C0D8.A00(-1962954713);
                C9W3 c9w3 = (C9W3) this.A00;
                if (c9w3.A04 == null) {
                    i = 1288114066;
                } else {
                    if (c9w3.A00()) {
                        c9w3.A00.setProgress(0);
                    }
                    i = 225431044;
                }
                C0D8.A01(i, iA00);
                return;
            default:
                iA00 = C18P.A04(intent, 389823647);
                MediaResource mediaResource = (MediaResource) intent.getParcelableExtra("resource");
                if (mediaResource == null) {
                    i = -1031157253;
                } else {
                    C9W3 c9w32 = (C9W3) this.A00;
                    MediaResource mediaResource2 = c9w32.A04;
                    if (mediaResource2 == null) {
                        i = 1008824739;
                    } else {
                        if (C24750yX.areEqual(GLD.A00(mediaResource2), GLD.A01(mediaResource))) {
                            MediaResource mediaResource3 = c9w32.A04;
                            HRG hrg = c9w32.A03;
                            ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(c9w32.A00, "progress", (int) Math.min(100.0d, (hrg != null ? hrg.B7l(mediaResource3) : 0.0d) * 100.0d));
                            objectAnimatorOfInt.setDuration(500L);
                            objectAnimatorOfInt.setInterpolator(new LinearInterpolator());
                            C0ID.A00(objectAnimatorOfInt);
                        }
                        i = 1555860684;
                    }
                }
                C0D8.A01(i, iA00);
                return;
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}

package p000X;

import android.animation.Animator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.analytics.ttrc.surface.mediaviewer.event.OnMediaSelected;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.p070ui.searchbar.ExpressionSearchBarView;
import com.facebook.messaging.sharedcontent.plugins.advancedcryptomedia.tabcontent.AdvancedCryptoSharedMediaTabContentImplementation;
import com.facebook.messaging.sharedimage.SharedMedia;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.TransportAgnosticLogging;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Ald */
/* loaded from: classes6.dex */
public final class C22439Ald extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f912$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22439Ald(Object obj, int i) {
        super(1);
        this.f912$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A00(Object obj, C22439Ald c22439Ald) {
        boolean z;
        MotionEvent motionEvent = (MotionEvent) obj;
        C24750yX.A0G(motionEvent, 0);
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                CV8 cv8 = (CV8) c22439Ald.A00;
                if (cv8.A05) {
                    VelocityTracker velocityTracker = cv8.A02;
                    if (velocityTracker != null) {
                        velocityTracker.computeCurrentVelocity(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
                    }
                    VelocityTracker velocityTracker2 = cv8.A02;
                    float yVelocity = velocityTracker2 != null ? velocityTracker2.getYVelocity() : 0.0f;
                    float f = cv8.A01;
                    BQE bqe = cv8.A04;
                    if (f < (-bqe.A00) || yVelocity < (-bqe.A05)) {
                        C27292Cs6 c27292Cs6 = cv8.A03;
                        c27292Cs6.A01.A05(C29914E1h.A00);
                        C140666i4 c140666i4 = c27292Cs6.A03.A00;
                        C23931BRi c23931BRi = (C23931BRi) ((C22571Anq) c140666i4.A06.getValue()).A00;
                        if (c23931BRi != null) {
                            C27017CnT c27017CnT = (C27017CnT) C273418w.A0D(c140666i4.A02);
                            ThreadKey threadKey = c140666i4.A03;
                            String str = c140666i4.A04;
                            String str2 = c23931BRi.A04;
                            int i = c23931BRi.A00;
                            C24750yX.A0G(str2, 2);
                            long jA00 = C7UE.A00(threadKey);
                            HI1 hi1 = new HI1(Arrays.asList(str2, C18N.A0l(i)));
                            PrivacyContext privacyContext = c27017CnT.A00;
                            Boolean boolValueOf = Boolean.valueOf(threadKey.A19());
                            Long lValueOf = Long.valueOf(jA00);
                            Object[] objArr = new Object[44];
                            Long lA0Z = C18O.A0Z();
                            Integer numA11 = AbstractC165607oQ.A11();
                            System.arraycopy(new Object[]{22, lA0Z, (byte) 0, 3L, numA11, lA0Z, (byte) 0, null, 9, lA0Z, (byte) 0, hi1, numA11, lA0Z, (byte) 0, null, 22, lA0Z, (byte) 0, null, 24, lA0Z, (byte) 0, boolValueOf, numA11, lA0Z, (byte) 0}, 0, objArr, 0, 27);
                            System.arraycopy(new Object[]{null, numA11, lA0Z, (byte) 0, null, numA11, lA0Z, (byte) 0, str, 22, lA0Z, (byte) 0, lValueOf, 22, lA0Z, (byte) 0, 108L}, 0, objArr, 27, 17);
                            TransportAgnosticLogging.logTalEventToPipe(privacyContext, 0, false, 11, objArr, AbstractC26664ChY.A00);
                            ((C144916pb) C273418w.A0D(c140666i4.A01)).A03();
                        }
                    } else {
                        C27292Cs6 c27292Cs62 = cv8.A03;
                        c27292Cs62.A02.A05(new C22397Akx(c27292Cs62.A00, 9));
                        c27292Cs62.A01.A05(C29913E1g.A00);
                    }
                    cv8.A05 = false;
                    VelocityTracker velocityTracker3 = cv8.A02;
                    if (velocityTracker3 != null) {
                        velocityTracker3.recycle();
                    }
                    cv8.A02 = null;
                    z = true;
                }
            } else if (action == 2) {
                CV8 cv82 = (CV8) c22439Ald.A00;
                float rawY = motionEvent.getRawY();
                float f2 = rawY - cv82.A00;
                float fAbs = Math.abs(f2);
                VelocityTracker velocityTracker4 = cv82.A02;
                if (velocityTracker4 != null) {
                    velocityTracker4.addMovement(MotionEvent.obtain(System.currentTimeMillis(), System.currentTimeMillis(), 2, 0.0f, rawY, 0));
                }
                if (!cv82.A05 && fAbs > cv82.A04.A04) {
                    cv82.A05 = true;
                    cv82.A03.A01.A05(C29915E1i.A00);
                }
                if (cv82.A05) {
                    BQE bqe2 = cv82.A04;
                    float fMin = Math.min(Math.max(bqe2.A01 * f2, bqe2.A03), bqe2.A02);
                    C27292Cs6 c27292Cs63 = cv82.A03;
                    c27292Cs63.A02.A05(new C29696Dwp(c27292Cs63.A00, fMin));
                }
                cv82.A01 = f2;
                z = cv82.A05;
            } else if (action != 3) {
            }
            return Boolean.valueOf(z);
        }
        CV8 cv83 = (CV8) c22439Ald.A00;
        float rawY2 = motionEvent.getRawY();
        cv83.A00 = rawY2;
        cv83.A01 = rawY2;
        cv83.A05 = false;
        VelocityTracker velocityTracker5 = cv83.A02;
        if (velocityTracker5 != null) {
            velocityTracker5.recycle();
        }
        cv83.A02 = VelocityTracker.obtain();
        z = false;
        return Boolean.valueOf(z);
    }

    public static Object A01(C22439Ald c22439Ald) {
        C140666i4 c140666i4 = ((C24917BnW) c22439Ald.A00).A00;
        C23931BRi c23931BRi = (C23931BRi) ((C22571Anq) c140666i4.A06.getValue()).A00;
        if (c23931BRi != null) {
            C27017CnT c27017CnT = (C27017CnT) C273418w.A0D(c140666i4.A02);
            ThreadKey threadKey = c140666i4.A03;
            String str = c140666i4.A04;
            String str2 = c23931BRi.A04;
            int i = c23931BRi.A00;
            boolean zA1Y = AbstractC22357AkI.A1Y(str2);
            long jA00 = C7UE.A00(threadKey);
            C36185HHz c36185HHz = new C36185HHz(Arrays.asList(str2, C18N.A0l(i)));
            PrivacyContext privacyContext = c27017CnT.A00;
            Long lA0Z = C18O.A0Z();
            Boolean boolValueOf = Boolean.valueOf(threadKey.A19());
            Long lValueOf = Long.valueOf(jA00);
            Object[] objArr = new Object[44];
            Byte bValueOf = Byte.valueOf(zA1Y ? (byte) 1 : (byte) 0);
            Integer numA11 = AbstractC165607oQ.A11();
            System.arraycopy(new Object[]{22, lA0Z, bValueOf, lA0Z, numA11, lA0Z, bValueOf, null, 9, lA0Z, bValueOf, c36185HHz, numA11, lA0Z, bValueOf, null, 22, lA0Z, bValueOf, null, 24, lA0Z, bValueOf, boolValueOf, numA11, lA0Z, bValueOf}, zA1Y ? 1 : 0, objArr, zA1Y ? 1 : 0, 27);
            System.arraycopy(new Object[]{null, numA11, lA0Z, bValueOf, null, numA11, lA0Z, bValueOf, str, 22, lA0Z, bValueOf, lValueOf, 22, lA0Z, bValueOf, 108L}, zA1Y ? 1 : 0, objArr, 27, 17);
            TransportAgnosticLogging.logTalEventToPipe(privacyContext, zA1Y ? 1 : 0, zA1Y, 11, objArr, AbstractC26662ChW.A00);
            AbstractC22352AkD.A1R(c23931BRi.A02);
            ((C144916pb) C273418w.A0D(c140666i4.A01)).A03();
        }
        return C0Es.A00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object A02(C22439Ald c22439Ald) {
        ImmutableList immutableList;
        C25078Bq7 c25078Bq7 = (C25078Bq7) c22439Ald.A00;
        C27016CnS c27016CnS = c25078Bq7.A03;
        List list = c25078Bq7.A07;
        InterfaceC164647mX interfaceC164647mX = c25078Bq7.A04;
        boolean zA0Q = C24750yX.A0Q(0, list, interfaceC164647mX);
        C27003CnF c27003CnF = c27016CnS.A00.A03;
        if (c27003CnF != null) {
            AdvancedCryptoSharedMediaTabContentImplementation advancedCryptoSharedMediaTabContentImplementation = c27003CnF.A00.A00;
            FbUserSession fbUserSession = advancedCryptoSharedMediaTabContentImplementation.A03;
            ThreadKey threadKey = advancedCryptoSharedMediaTabContentImplementation.A0D;
            SharedMedia sharedMediaA03 = SharedMedia.A03(threadKey, interfaceC164647mX, null, 0);
            InterfaceC875945w interfaceC875945wA00 = C1ON.A00();
            MediaResource mediaResource = sharedMediaA03.A03;
            String strA02 = mediaResource.A02();
            C2M9 c2m9 = threadKey.A06;
            C24750yX.A0B(c2m9);
            interfaceC875945wA00.Cjl(new OnMediaSelected(c2m9, mediaResource.A0R, strA02, "thread_settings"));
            AbstractC165607oQ.A1O(advancedCryptoSharedMediaTabContentImplementation.A0A);
            C0X0 c0x0 = advancedCryptoSharedMediaTabContentImplementation.A01;
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (Object obj : list) {
                InterfaceC164647mX interfaceC164647mX2 = (InterfaceC164647mX) obj;
                if (interfaceC164647mX2 instanceof C5WZ) {
                    ImmutableList immutableList2 = ((C5WZ) interfaceC164647mX2).A01;
                    if (immutableList2 != null && !immutableList2.isEmpty()) {
                        arrayListA0t.add(obj);
                    }
                } else if ((interfaceC164647mX2 instanceof C113945We) && ((C113945We) interfaceC164647mX2).A00 != null) {
                    arrayListA0t.add(obj);
                }
            }
            ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0t);
            Iterator it = arrayListA0t.iterator();
            while (it.hasNext()) {
                arrayListA1R.add(SharedMedia.A03(threadKey, (InterfaceC164647mX) it.next(), null, 0));
            }
            ImmutableList immutableListA00 = AbstractC07670Bu.A00(arrayListA1R);
            CKB ckb = CKB.A06;
            C5WZ c5wz = interfaceC164647mX instanceof C5WZ ? (C5WZ) interfaceC164647mX : null;
            boolean z = false;
            if (c5wz != null && (immutableList = c5wz.A01) != null && AbstractC165607oQ.A1b(immutableList) == zA0Q) {
                z = ((Photo) ((C5WZ) interfaceC164647mX).A01.get(0)).A0I;
            } else if (interfaceC164647mX instanceof C113945We) {
                z = ((C113945We) interfaceC164647mX).A00.A0M;
            }
            AbstractC26514Cen.A00(c0x0, fbUserSession, threadKey, null, ckb, sharedMediaA03, immutableListA00, "armadillo_thread_gallery", null, 0, z, false, false);
            advancedCryptoSharedMediaTabContentImplementation.A0I.A05(fbUserSession, AdvancedCryptoSharedMediaTabContentImplementation.A0l);
        }
        return C0Es.A00;
    }

    public static Object A03(C22439Ald c22439Ald) throws Resources.NotFoundException {
        C52699Prr c52699Prr = (C52699Prr) c22439Ald.A00;
        Context context = c52699Prr.A00;
        View viewInflate = LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e037e, (ViewGroup) null);
        Drawable drawable = ((ImageView) viewInflate.findViewById(R.id._name_removed__res_0x7f0b15e3)).getDrawable();
        AnimatedVectorDrawable animatedVectorDrawable = drawable instanceof AnimatedVectorDrawable ? (AnimatedVectorDrawable) drawable : null;
        C41681s6 c41681s6 = c52699Prr.A04;
        Context context2 = c52699Prr.A00;
        Activity activityA04 = C0DE.A04(context2);
        if (activityA04 == null) {
            C24750yX.A0K(context2, C18M.A00(2));
            activityA04 = (Activity) context2;
        }
        JRN jrn = new JRN(null, null, AbstractC93744aC.A0k(context.getResources(), R.string._name_removed__res_0x7f14019b));
        C22439Ald c22439Ald2 = new C22439Ald(c52699Prr, 2);
        Integer num = C0RG.A00;
        C41892JrD c41892JrD = new C41892JrD(activityA04, viewInflate, null, jrn, null, null, c41681s6, num, null, "", null, c22439Ald2, null, 0, false, true);
        AbstractC22352AkD.A0R(viewInflate, R.id._name_removed__res_0x7f0b15e6).A10(new C38567IQi(null, null, EnumC39762IuV.A02, EnumC39829Iva.A02, num, AbstractC93744aC.A0k(context.getResources(), R.string._name_removed__res_0x7f140199), new C22439Ald(c52699Prr, 1), true));
        C41892JrD.A01(c52699Prr.A01, c41892JrD);
        if (animatedVectorDrawable != null) {
            animatedVectorDrawable.start();
        }
        return C0Es.A00;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C2QP c2qp;
        FbUserSession fbUserSession;
        Integer num;
        int i;
        Integer numValueOf;
        Integer num2;
        Function0 function0;
        String str;
        C48c c48cPutBoolean;
        C9wM c9wM;
        HO4 ho4;
        Integer num3;
        C4b5 c4b5A0F;
        View.OnClickListener onClickListener;
        C30501Oc c30501Oc;
        C30511Od c30511Od;
        switch (this.f912$t) {
            case 0:
                return A03(this);
            case 1:
                ((C52699Prr) this.A00).A01.A02();
                return C0Es.A00;
            case 2:
                function0 = ((C52699Prr) this.A00).A08;
                function0.invoke();
                return C0Es.A00;
            case 3:
                return A02(this);
            case 4:
                function0 = ((C109155Ak) this.A00).A01;
                function0.invoke();
                return C0Es.A00;
            case 5:
                if (((C2KK) obj).A00 > 0.0f) {
                    AdvancedCryptoSharedMediaTabContentImplementation advancedCryptoSharedMediaTabContentImplementation = ((C24088Ba9) this.A00).A00.A01.A00;
                    advancedCryptoSharedMediaTabContentImplementation.A0C.A0E(null, new C22538AnI(41, C29975E3q.A01(advancedCryptoSharedMediaTabContentImplementation, 15), advancedCryptoSharedMediaTabContentImplementation));
                }
                return C0Es.A00;
            case 6:
                c4b5A0F = (C4b5) obj;
                onClickListener = ((C196449Nn) this.A00).A03;
                AbstractC22354AkF.A15(onClickListener, c4b5A0F);
                return C0Es.A00;
            case 7:
            case 8:
            case 9:
            default:
                c4b5A0F = AbstractC165617oR.A0F(obj);
                onClickListener = ((C196449Nn) this.A00).A03;
                AbstractC22354AkF.A15(onClickListener, c4b5A0F);
                return C0Es.A00;
            case 10:
                long jA07 = AnonymousClass001.A07(obj);
                C25721C6s c25721C6s = (C25721C6s) this.A00;
                C273418w.A0G(c25721C6s.A04);
                FbUserSession fbUserSession2 = c25721C6s.A00;
                if (fbUserSession2 != null) {
                    C27848D9r.A01(fbUserSession2, jA07);
                    return C0Es.A00;
                }
                str = "fbUserSession";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 11:
                c4b5A0F = AbstractC165617oR.A0F(obj);
                onClickListener = (View.OnClickListener) this.A00;
                AbstractC22354AkF.A15(onClickListener, c4b5A0F);
                return C0Es.A00;
            case 12:
                c4b5A0F = AbstractC165617oR.A0F(obj);
                onClickListener = (View.OnClickListener) this.A00;
                if (onClickListener != null) {
                    AbstractC22354AkF.A15(onClickListener, c4b5A0F);
                }
                return C0Es.A00;
            case 13:
                C30501Oc c30501Oc2 = (C30501Oc) obj;
                C24750yX.A0G(c30501Oc2, 0);
                C30511Od c30511Od2 = C30511Od.A00;
                c30501Oc2.A00(c30511Od2);
                c30501Oc2.A00(c30511Od2);
                c30501Oc2.A00(c30511Od2);
                FbUserSession fbUserSession3 = ((C6VT) this.A00).A0E;
                c30501Oc2.A00(new InterfaceC90574Ko(fbUserSession3) { // from class: X.6VW
                    public final FbUserSession A00;

                    public C6VW(FbUserSession fbUserSession32) {
                        this.A00 = fbUserSession32;
                    }

                    @Override // p000X.InterfaceC90574Ko
                    public boolean isEnabled() {
                        return AbstractC119615kT.A00();
                    }
                });
                c30501Oc2.A00(new C39641oA(fbUserSession32));
                c30501Oc2.A00(c30511Od2);
                c30501Oc2.A00(new C6VX(fbUserSession32));
                c30501Oc2.A00(new C39661oC(fbUserSession32));
                c30501Oc2.A00(c30511Od2);
                C28404DZp.A00(fbUserSession32, c30501Oc2, c30511Od2);
                return C0Es.A00;
            case 14:
                c30501Oc = (C30501Oc) obj;
                C24750yX.A0G(c30501Oc, 0);
                c30511Od = C30511Od.A00;
                c30501Oc.A00(c30511Od);
                c30501Oc.A00(c30511Od);
                c30501Oc.A00(c30511Od);
                c30501Oc.A00(c30511Od);
                FbUserSession fbUserSession4 = ((C6VT) this.A00).A0E;
                c30501Oc.A00(new C6VZ(fbUserSession4));
                c30501Oc.A00(new C135046Va(fbUserSession4));
                c30501Oc.A00(c30511Od);
                c30501Oc.A00(c30511Od);
                c30501Oc.A00(c30511Od);
                c30501Oc.A00(c30511Od);
                c30501Oc.A00(c30511Od);
                c30501Oc.A00(c30511Od);
                c30501Oc.A00(new C135056Vb(fbUserSession4));
                c30501Oc.A00(new C135066Vc(fbUserSession4));
                c30501Oc.A00(c30511Od);
                c30501Oc.A00(c30511Od);
                c30501Oc.A00(c30511Od);
                c30501Oc.A00(c30511Od);
                c30501Oc.A00(c30511Od);
                c30501Oc.A00(c30511Od);
                return C0Es.A00;
            case 15:
                c30501Oc = (C30501Oc) obj;
                C24750yX.A0G(c30501Oc, 0);
                c30511Od = C30511Od.A00;
                c30501Oc.A00(c30511Od);
                c30501Oc.A00(c30511Od);
                c30501Oc.A00(c30511Od);
                c30501Oc.A00(c30511Od);
                c30501Oc.A00(c30511Od);
                c30501Oc.A00(new C135086Ve(((C6VT) this.A00).A0E));
                c30501Oc.A00(c30511Od);
                return C0Es.A00;
            case 16:
            case 17:
                c4b5A0F = AbstractC165617oR.A0F(obj);
                onClickListener = ((C23910BQn) this.A00).A03;
                AbstractC22354AkF.A15(onClickListener, c4b5A0F);
                return C0Es.A00;
            case 18:
                ((C9OR) this.A00).A00.Buc();
                return C0Es.A00;
            case 19:
                C25153BrK c25153BrK = (C25153BrK) this.A00;
                C29X c29x = C25153BrK.A04;
                ho4 = c25153BrK.A01;
                if (ho4 != null) {
                    num3 = C0RG.A01;
                    ho4.CEi(num3);
                }
                return C0Es.A00;
            case 20:
                C25153BrK c25153BrK2 = (C25153BrK) this.A00;
                C29X c29x2 = C25153BrK.A04;
                ho4 = c25153BrK2.A01;
                if (ho4 != null) {
                    num3 = C0RG.A0C;
                    ho4.CEi(num3);
                }
                return C0Es.A00;
            case 21:
                C25153BrK c25153BrK3 = (C25153BrK) this.A00;
                C29X c29x3 = C25153BrK.A04;
                ho4 = c25153BrK3.A01;
                if (ho4 != null) {
                    num3 = C0RG.A0N;
                    ho4.CEi(num3);
                }
                return C0Es.A00;
            case 22:
                C25153BrK c25153BrK4 = (C25153BrK) this.A00;
                C29X c29x4 = C25153BrK.A04;
                ho4 = c25153BrK4.A01;
                if (ho4 != null) {
                    num3 = C0RG.A0Y;
                    ho4.CEi(num3);
                }
                return C0Es.A00;
            case 23:
                C169447vx c169447vx = C169447vx.A03;
                C9LP c9lp = (C9LP) this.A00;
                c169447vx.A07(c9lp.A00, c9lp.A03.A05, c9lp.A02, AbstractC93734aB.A0m(c9lp.A01));
                return C0Es.A00;
            case 24:
                C27173Cq4 c27173Cq4 = ((C9KU) this.A00).A02;
                C95T c95t = (C95T) C273418w.A0D(c27173Cq4.A00);
                C181488gO c181488gO = c27173Cq4.A01;
                c48cPutBoolean = C273418w.A0A(c95t.A02);
                c48cPutBoolean.CkF(C18O.A0K(C95T.A00(c95t.A00), C95T.A01(c95t, c181488gO)), String.valueOf(c181488gO.Auf()));
                c48cPutBoolean.commit();
                return C0Es.A00;
            case 25:
                C27247CrL c27247CrL = ((C195769Kx) this.A00).A02;
                C94v c94v = (C94v) C273418w.A0D(c27247CrL.A01.A00);
                C181488gO c181488gO2 = c27247CrL.A02;
                C0M4 c0m4A0I = AbstractC165607oQ.A0I(c94v.A02);
                ThreadSummary threadSummary = c181488gO2.A05;
                String strA00 = C1281061o.A01(threadSummary != null ? threadSummary.A0i : null) ? AbstractC165597oP.A00(637) : "msgr_bc_multi_reaction_long_press_nux_shown_times";
                c0m4A0I.get();
                String str2 = C1281061o.A01(threadSummary != null ? threadSummary.A0i : null) ? "msgr_open_multi_reaction_long_press_nux_row_id" : "msgr_bc_multi_reaction_long_press_nux_row_id";
                C0M4 c0m4 = c94v.A03.A00;
                FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m4);
                C28051Cd c28051Cd = c94v.A00;
                str = "userNuxPrefKey";
                if (c28051Cd != null) {
                    if (!fbSharedPreferencesA0R.Ac7(C18O.A0K(c28051Cd.A06(str2), String.valueOf(c181488gO2.Auf())), false)) {
                        FbSharedPreferences fbSharedPreferencesA0R2 = C18N.A0R(c0m4);
                        C28051Cd c28051Cd2 = c94v.A00;
                        if (c28051Cd2 != null) {
                            int iAtr = fbSharedPreferencesA0R2.Atr(C18O.A0K(c28051Cd2, strA00), 0);
                            C48c c48cA0U = C18P.A0U(c0m4);
                            C28051Cd c28051Cd3 = c94v.A00;
                            if (c28051Cd3 != null) {
                                C18O.A1H(c48cA0U, C18O.A0K(c28051Cd3, strA00), iAtr);
                                C48c c48cA0U2 = C18P.A0U(c0m4);
                                C28051Cd c28051Cd4 = c94v.A00;
                                if (c28051Cd4 != null) {
                                    c48cPutBoolean = c48cA0U2.putBoolean(C18O.A0K(c28051Cd4.A06(str2), String.valueOf(c181488gO2.Auf())), true);
                                    c48cPutBoolean.commit();
                                }
                            }
                        }
                    }
                    return C0Es.A00;
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 26:
                function0 = ((C25071Bq0) this.A00).A01;
                function0.invoke();
                return C0Es.A00;
            case 27:
                ((C25071Bq0) this.A00).A00.onClick(AbstractC165617oR.A0F(obj).A00());
                return C0Es.A00;
            case 28:
                c9wM = ((C195779Ky) this.A00).A02;
                c9wM.A00();
                return C0Es.A00;
            case 29:
                c9wM = ((C195859Lg) this.A00).A04;
                c9wM.A00();
                return C0Es.A00;
            case 30:
                C1075453g c1075453g = (C1075453g) this.A00;
                Animator animator = (Animator) AbstractC22352AkD.A0m(c1075453g);
                if (animator != null) {
                    if (animator.isStarted()) {
                        animator.end();
                    }
                    c1075453g.A01(null);
                }
                return C0Es.A00;
            case 31:
                return A01(this);
            case 32:
                return ((Function1) this.A00).invoke(AbstractC22355AkG.A0M(obj).A00());
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return A00(obj, this);
            case 34:
                function0 = ((C9NY) this.A00).A02;
                function0.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return Boolean.valueOf(((GestureDetector) this.A00).onTouchEvent(AbstractC22355AkG.A0M(obj).A00()));
            case 36:
                C136506ad c136506ad = ((C138006dI) this.A00).A05;
                if (c136506ad == null) {
                    throw AnonymousClass001.A0O();
                }
                C136456aY c136456aY = c136506ad.A00;
                if (c136456aY.A0C) {
                    C273418w.A0G(c136456aY.A0c);
                    c136456aY.A0h.Cr8();
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                function0 = (Function0) this.A00;
                function0.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C25000Bor.A05((C25000Bor) this.A00);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C25000Bor c25000Bor = (C25000Bor) this.A00;
                c2qp = c25000Bor.A03;
                fbUserSession = c25000Bor.A00;
                num = C0RG.A1G;
                i = c25000Bor.A02.A00;
                numValueOf = Integer.valueOf(i);
                num2 = C0RG.A01;
                C2QP.A07(fbUserSession, new C27174Cq5(num2, i), null, c2qp, num, numValueOf, true);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            case 44:
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                E8J e8j = ((C24643Bj6) this.A00).A01;
                if (e8j != null) {
                    e8j.BwH();
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C25001Bos.A05((C25001Bos) this.A00);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C25001Bos c25001Bos = (C25001Bos) this.A00;
                c2qp = c25001Bos.A03;
                fbUserSession = c25001Bos.A00;
                num = C0RG.A1G;
                i = c25001Bos.A02.A00;
                numValueOf = Integer.valueOf(i);
                num2 = C0RG.A00;
                C2QP.A07(fbUserSession, new C27174Cq5(num2, i), null, c2qp, num, numValueOf, true);
                return C0Es.A00;
            case 45:
                C25746CBk c25746CBk = (C25746CBk) obj;
                C24750yX.A0G(c25746CBk, 0);
                C25724C6v c25724C6v = (C25724C6v) this.A00;
                c25724C6v.A03 = c25746CBk;
                C22388Ako.A04(c25746CBk, c25724C6v, 134);
                return C0Es.A00;
            case 46:
                ((C24290BdP) this.A00).A02.A00.Buc();
                return C0Es.A00;
            case 47:
                String strA0v = AbstractC22356AkH.A0v(obj);
                JWI jwi = ((ExpressionSearchBarView) this.A00).A01;
                if (jwi != null) {
                    jwi.A00(strA0v);
                }
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return C117625fw.A00((C58462jc) obj, null);
            case 49:
                C24750yX.A0G(obj, 0);
                ((C24291BdQ) this.A00).A00.A00(obj);
                return C0Es.A00;
        }
    }
}

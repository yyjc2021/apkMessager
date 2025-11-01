package p000X;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;
import android.text.format.DateUtils;
import android.view.View;
import android.widget.ImageView;
import com.facebook.messaging.polling.plugins.core.openpolldetailsdata.OpenPollDetailsDataImplementation;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.proxygen.TraceFieldType;
import com.google.android.gms.common.GoogleApiAvailability;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.DnJ */
/* loaded from: classes6.dex */
public final class C29110DnJ extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f1488$t;
    public final long A00;
    public final Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29110DnJ(int i, long j, Object obj, Object obj2) {
        super(0);
        this.f1488$t = i;
        this.A00 = j;
        this.A02 = obj;
        this.A01 = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:137:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01ee A[PHI: r5
      0x01ee: PHI (r5v12 X.S7C) = (r5v14 X.S7C), (r5v14 X.S7C), (r5v15 X.S7C) binds: [B:160:0x01e8, B:162:0x01ec, B:158:0x01e2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x02a2  */
    /* JADX WARN: Type inference failed for: r4v13, types: [X.TcA] */
    /* JADX WARN: Type inference failed for: r9v4, types: [X.2Wq, com.facebook.msys.mca.MailboxFeature] */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        long j;
        long jA06;
        boolean z;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm;
        MailboxFutureImpl mailboxFutureImplA04;
        Object c25747CBl;
        int i;
        C56582SIw c56582SIw;
        int iA00;
        S7C s7c;
        AbstractC56446S6v abstractC56446S6vA0j;
        C56440S6p c56440S6p;
        C104524v2 c104524v2;
        List list;
        String strA05;
        long jCurrentTimeMillis;
        Integer num;
        String strA052;
        long jCurrentTimeMillis2;
        int i2;
        Boolean bool;
        C56332fO c56332fO;
        int iA04;
        C104524v2 c104524v22;
        List list2;
        int iA042;
        switch (this.f1488$t) {
            case 0:
                C58452TGr c58452TGr = ((C56444S6t) this.A02).A06;
                C58734Tbl c58734Tbl = c58452TGr.A04;
                if (!AbstractC57410Smo.A00(c58734Tbl) && !c58452TGr.A0B) {
                    s7c = c58734Tbl.A0a.A09;
                    S7C s7c2 = s7c.A08;
                    if (s7c2 != null) {
                        abstractC56446S6vA0j = s7c2.A0j();
                    }
                    UCE uce = (UCE) this.A01;
                    C56440S6p c56440S6p2 = new C56440S6p();
                    c56440S6p2.A00 = uce;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c56440S6p = c56440S6p2;
                    long j2 = this.A00;
                    S7F s7fA0j = s7c.A0j();
                    C24750yX.A0F(s7fA0j);
                    c56440S6p.A07(s7fA0j, 0.0f, j2);
                    return C0Es.A00;
                }
                s7c = c58734Tbl.A0a.A09;
                abstractC56446S6vA0j = s7c.A08;
                if (abstractC56446S6vA0j != null) {
                    ?? r4 = abstractC56446S6vA0j.A08;
                    c56440S6p = r4;
                    if (r4 == 0) {
                        UCE uce2 = (UCE) this.A01;
                        C56440S6p c56440S6p22 = new C56440S6p();
                        c56440S6p22.A00 = uce2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c56440S6p = c56440S6p22;
                    }
                    long j22 = this.A00;
                    S7F s7fA0j2 = s7c.A0j();
                    C24750yX.A0F(s7fA0j2);
                    c56440S6p.A07(s7fA0j2, 0.0f, j22);
                }
                return C0Es.A00;
            case 1:
                ((EA3) AbstractC165617oR.A0o((C0M4) this.A01)).BgN(((C10700Qz) this.A02).element, this.A00);
                return C0Es.A00;
            case 2:
                C56582SIw c56582SIw2 = (C56582SIw) AbstractC165617oR.A0o(this.A01);
                j = this.A00;
                jA06 = AbstractC22355AkG.A06(((OpenPollDetailsDataImplementation) this.A02).A01);
                z = false;
                interfaceExecutorC879147rARm = c56582SIw2.mMailboxApiHandleMetaProvider.ARm(0);
                mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                c25747CBl = new C25747CBl(interfaceExecutorC879147rARm, c56582SIw2);
                i = 5;
                c56582SIw = c56582SIw2;
                C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new C59116TiT(i, j, jA06, c25747CBl, c56582SIw, mailboxFutureImplA04), z);
                return mailboxFutureImplA04;
            case 3:
                C104654vH c104654vH = (C104654vH) this.A02;
                c104524v2 = c104654vH.A01;
                list = (List) this.A01;
                strA05 = c104654vH.A05();
                jCurrentTimeMillis = System.currentTimeMillis() - this.A00;
                num = C0RG.A0C;
                AbstractC165637oT.A1P(list, strA05, num);
                C24750yX.A0G(c104524v2, 0);
                c56332fO = new C56332fO(C18O.A0A(c104524v2.A03, AbstractC93724aA.A00(1020)), 29);
                C152957Dg c152957DgA0A = c104524v2.A0A(list, jCurrentTimeMillis);
                LinkedHashMap linkedHashMapA10 = C18N.A10();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                try {
                    iA04 = GoogleApiAvailability.A00.A04(c104524v2.A02);
                } catch (Throwable unused) {
                    iA04 = 8;
                }
                linkedHashMapA10.put(MJX.A0E.value, String.valueOf(iA04));
                if (C0JZ.A00(c56332fO)) {
                    String str = c104524v2.A01;
                    if (str == null) {
                        str = c104524v2.A04;
                    }
                    c56332fO.A0C("session_id", str);
                    C104524v2.A05(TIA.A00(strA05), c152957DgA0A, c56332fO, c104524v2, linkedHashMapA10);
                    c56332fO.A0C("error_message", AbstractC157537aC.A01(num));
                    c56332fO.A0C(TraceFieldType.ErrorCode, String.valueOf(AbstractC157537aC.A00(num)));
                    c56332fO.Beo();
                }
                return C0Es.A00;
            case 4:
                C104654vH c104654vH2 = (C104654vH) this.A02;
                C104524v2 c104524v23 = c104654vH2.A01;
                List list3 = (List) this.A01;
                ArrayList arrayListA1R = AnonymousClass177.A1R(list3);
                Iterator it = list3.iterator();
                while (it.hasNext()) {
                    arrayListA1R.add(((OYk) it.next()).BEN());
                }
                strA052 = c104654vH2.A05();
                jCurrentTimeMillis2 = System.currentTimeMillis() - this.A00;
                i2 = 0;
                bool = false;
                list2 = arrayListA1R;
                c104524v22 = c104524v23;
                C24750yX.A0G(c104524v22, i2);
                c56332fO = new C56332fO(C18O.A0A(c104524v22.A03, C18M.A00(349)), 30);
                C152957Dg c152957DgA0A2 = c104524v22.A0A(list2, jCurrentTimeMillis2);
                LinkedHashMap linkedHashMapA102 = C18N.A10();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                linkedHashMapA102.put(MJX.A0I.value, bool.toString());
                try {
                    iA042 = GoogleApiAvailability.A00.A04(c104524v22.A02);
                } catch (Throwable unused2) {
                    iA042 = 8;
                }
                linkedHashMapA102.put(MJX.A0E.value, String.valueOf(iA042));
                if (C0JZ.A00(c56332fO)) {
                    String str2 = c104524v22.A01;
                    if (str2 == null) {
                        str2 = c104524v22.A04;
                    }
                    c56332fO.A0C("session_id", str2);
                    C104524v2.A05(TIA.A00(strA052), c152957DgA0A2, c56332fO, c104524v22, linkedHashMapA102);
                    c56332fO.Beo();
                }
                return C0Es.A00;
            case 5:
                C104654vH c104654vH3 = (C104654vH) this.A02;
                c104524v2 = c104654vH3.A01;
                list = (List) this.A01;
                strA05 = c104654vH3.A05();
                jCurrentTimeMillis = System.currentTimeMillis() - this.A00;
                num = C0RG.A15;
                AbstractC165637oT.A1P(list, strA05, num);
                C24750yX.A0G(c104524v2, 0);
                c56332fO = new C56332fO(C18O.A0A(c104524v2.A03, AbstractC93724aA.A00(1020)), 29);
                C152957Dg c152957DgA0A3 = c104524v2.A0A(list, jCurrentTimeMillis);
                LinkedHashMap linkedHashMapA103 = C18N.A10();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                iA04 = GoogleApiAvailability.A00.A04(c104524v2.A02);
                linkedHashMapA103.put(MJX.A0E.value, String.valueOf(iA04));
                if (C0JZ.A00(c56332fO)) {
                }
                return C0Es.A00;
            case 6:
                C104654vH c104654vH4 = (C104654vH) this.A02;
                C104524v2 c104524v24 = c104654vH4.A01;
                List list4 = (List) this.A01;
                strA052 = c104654vH4.A05();
                jCurrentTimeMillis2 = System.currentTimeMillis() - this.A00;
                bool = true;
                C24750yX.A0H(list4, 1, strA052);
                i2 = 0;
                list2 = list4;
                c104524v22 = c104524v24;
                C24750yX.A0G(c104524v22, i2);
                c56332fO = new C56332fO(C18O.A0A(c104524v22.A03, C18M.A00(349)), 30);
                C152957Dg c152957DgA0A22 = c104524v22.A0A(list2, jCurrentTimeMillis2);
                LinkedHashMap linkedHashMapA1022 = C18N.A10();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                linkedHashMapA1022.put(MJX.A0I.value, bool.toString());
                iA042 = GoogleApiAvailability.A00.A04(c104524v22.A02);
                linkedHashMapA1022.put(MJX.A0E.value, String.valueOf(iA042));
                if (C0JZ.A00(c56332fO)) {
                }
                return C0Es.A00;
            case 7:
                C38512IOf c38512IOf = (C38512IOf) this.A02;
                InterfaceC89594Fw interfaceC89594Fw = C38512IOf.A02;
                c38512IOf.A00.postDelayed(new RunnableC42949KSb((C2JG) this.A01), this.A00);
                return AbstractC22352AkD.A0K(new C22464Am4(c38512IOf, 45));
            case 8:
                C40173J3m c40173J3m = (C40173J3m) this.A02;
                MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(c40173J3m.A01);
                j = this.A00;
                InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rARm2);
                C18P.A1A(mailboxFutureImplA042, interfaceExecutorC879147rARm2, new C59118TiV(5, j, mailboxFeatureA0Z, mailboxFutureImplA042), false);
                ?? r9 = (C52742Wq) C273418w.A0D(c40173J3m.A01);
                Number number = (Number) this.A01;
                jA06 = number != null ? number.longValue() : AbstractC76803hP.A01(c40173J3m.A00);
                z = false;
                interfaceExecutorC879147rARm = r9.mMailboxApiHandleMetaProvider.ARm(0);
                mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                c25747CBl = new C25737CBb(r9, interfaceExecutorC879147rARm);
                i = 3;
                c56582SIw = r9;
                C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new C59116TiT(i, j, jA06, c25747CBl, c56582SIw, mailboxFutureImplA04), z);
                return mailboxFutureImplA04;
            case 9:
                C43081up c43081upA01 = AbstractC42831uN.A01();
                C190478y3 c190478y3 = (C190478y3) this.A02;
                if (c190478y3.A01 != null) {
                    long j3 = this.A00;
                    if (j3 != -1) {
                        AbstractC42681u7.A02(null, null, new C29047Dm9(c190478y3, this.A01, null, 7, j3), c43081upA01, 3);
                    }
                }
                return AbstractC22352AkD.A0K(new C187658sI(c43081upA01, 22));
            case 10:
                C9KC c9kc = (C9KC) this.A02;
                long seconds = this.A00 - TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis());
                if (c9kc.A01.A01) {
                    return "";
                }
                String elapsedTime = seconds > 0 ? DateUtils.formatElapsedTime(seconds) : DateUtils.formatElapsedTime(0L);
                C24750yX.A0C(elapsedTime);
                return elapsedTime;
            case 11:
                IQE iqe = (IQE) this.A02;
                long j4 = IQE.A08;
                MigColorScheme migColorScheme = iqe.A05;
                EnumC34131dQ enumC34131dQ = EnumC34131dQ.A0H;
                EnumC45771zl enumC45771zl = EnumC45771zl.SIZE_32;
                ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
                C29Y c29y = C29X.A02;
                return new C4A4(scaleType, enumC34131dQ, enumC45771zl, AbstractC165627oS.A0X(((C479229a) this.A01).A06, AbstractC165647oU.A0P(null, C0RG.A00, 0, this.A00), EnumC51922Rv.LOCAL, "IMAGE_ANIMATION_KEY"), EnumC45781zm.A0J, migColorScheme, C0RG.A01);
            case 12:
            case 13:
            default:
                C479229a c479229a = (C479229a) this.A01;
                long j5 = this.A00;
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                gradientDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
                EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A0L;
                gradientDrawable.setColors(new int[]{AbstractC42038JuL.A03(c479229a, enumC40033Iyx, null), AbstractC42038JuL.A03(c479229a, enumC40033Iyx, null), AbstractC42038JuL.A03(c479229a, EnumC40033Iyx.A0K, null), AbstractC42038JuL.A03(c479229a, EnumC40033Iyx.A0J, null)});
                float[] fArr = {0.0f, 0.0f, 0.0f, 0.0f, AbstractC22358AkJ.A01(c479229a, j5), AbstractC22358AkJ.A01(c479229a, j5), AbstractC22358AkJ.A01(c479229a, j5), AbstractC22358AkJ.A01(c479229a, j5)};
                AbstractC22353AkE.A1W(fArr, 0.0f, 0, 1, 2);
                gradientDrawable.setCornerRadii(fArr);
                return gradientDrawable;
            case 14:
                InterfaceC162197iL interfaceC162197iL = (InterfaceC162197iL) this.A01;
                long j6 = this.A00;
                C29Y c29y2 = C29X.A02;
                return AbstractC40497JGq.A00(interfaceC162197iL, AbstractC22362AkN.A0S(null, AbstractC165607oQ.A0q(C0RG.A00, 100.0f, 0), 100.0f, 0), j6);
            case 15:
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f);
                long j7 = this.A00;
                TimeInterpolator timeInterpolator = (TimeInterpolator) this.A02;
                Object obj = this.A01;
                valueAnimatorOfFloat.setDuration(j7);
                valueAnimatorOfFloat.setInterpolator(timeInterpolator);
                C22808As2.A01(valueAnimatorOfFloat, obj, 23);
                return valueAnimatorOfFloat;
            case 16:
                if (!((C38474IMt) this.A02).A04) {
                    return null;
                }
                C479229a c479229a2 = (C479229a) this.A01;
                int iA03 = AbstractC42038JuL.A03(c479229a2, EnumC40033Iyx.A02, null);
                Integer numValueOf = Integer.valueOf(iA03);
                long jA0H = AbstractC165627oS.A0H();
                long j8 = this.A00;
                C1287564u c1287564uA0K = AbstractC22356AkH.A0K(c479229a2.A06, 0);
                AnonymousClass277 anonymousClass277 = AnonymousClass277.ALL;
                AbstractC22355AkG.A1B(c1287564uA0K, AbstractC22359AkK.A0o(c1287564uA0K, c479229a2, anonymousClass277, numValueOf, iA03), anonymousClass277, jA0H);
                c1287564uA0K.A04(AbstractC165617oR.A02(c479229a2, j8));
                return c1287564uA0K.A01();
            case 17:
                return Integer.valueOf(((IRM) this.A02).A0B.size() * AbstractC165617oR.A02((C479229a) this.A01, this.A00));
            case 18:
                C479229a c479229a3 = (C479229a) this.A01;
                long j9 = IQD.A08;
                C41681s6 c41681s6 = c479229a3.A06;
                C38577IQt c38577IQt = (C38577IQt) this.A02;
                Integer num2 = C38577IQt.A07;
                KOR kor = c38577IQt.A02;
                float fA01 = C49502Gb.A01(this.A00);
                C41780JnQ c41780JnQ = c38577IQt.A03;
                String str3 = c41780JnQ != null ? c41780JnQ.A04 : null;
                C24750yX.A0G(kor, 1);
                int iA01 = AbstractC22356AkH.A01(c41681s6, IQD.A08);
                int i3 = kor.A00;
                boolean zA1T = C18O.A1T(((iA01 * i3) > fA01 ? 1 : ((iA01 * i3) == fA01 ? 0 : -1)));
                int i4 = kor.A01;
                int i5 = 0;
                for (int i6 = 0; i6 < i4; i6++) {
                    int i7 = 0;
                    for (int i8 = 0; i8 < i3; i8++) {
                        JAJ jaj = (JAJ) kor.A02.get((i3 * i6) + i8);
                        C24750yX.A0G(jaj, 1);
                        IQD iqd = new IQD();
                        iqd.A02 = jaj;
                        iqd.A01 = i4;
                        iqd.A00 = i3;
                        iqd.A07 = zA1T;
                        iqd.A04 = false;
                        iqd.A05 = false;
                        iqd.A06 = false;
                        iqd.A03 = str3;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C44301x5 c44301x5 = new C44301x5();
                        if (!zA1T) {
                            float f = fA01 / i3;
                            iA00 = f != -1.0f ? AbstractC22355AkG.A00((int) f) : View.MeasureSpec.makeMeasureSpec(0, 0);
                        }
                        iqd.measure(c41681s6, iA00, View.MeasureSpec.makeMeasureSpec(0, 0), c44301x5);
                        int i9 = c44301x5.A00;
                        if (i7 < i9) {
                            i7 = i9;
                        }
                    }
                    i5 += i7;
                }
                return Integer.valueOf(AbstractC22356AkH.A02(c479229a3, AbstractC165617oR.A07(i5)));
        }
    }
}

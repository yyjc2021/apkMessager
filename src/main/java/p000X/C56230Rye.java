package p000X;

import com.facebook.msys.cql.dataclasses.ReadOnlyMessageMetadataDataclassAdapter;
import com.facebook.msys.cql.dataclasses.XmaDataclassAdapter;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.CQLResultSet;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import com.facebook.tam.mca.MailboxTamJNI;
import com.facebook.tamreportingshim.mca.MailboxTamReportingShimJNI;
import com.facebook.threadbans.mca.MailboxThreadBansJNI;
import com.facebook.threadcapability.mca.MailboxThreadCapabilityJNI;
import com.facebook.threademoji.mca.MailboxThreadEmojiJNI;
import com.facebook.threadmembers.mca.MailboxThreadMembersJNI;
import com.facebook.topbanners.mca.MailboxTopBannersJNI;
import com.facebook.translation.mca.MailboxTranslationJNI;
import com.facebook.typingindicator.mca.MailboxTypingIndicatorJNI;
import com.mapbox.mapboxsdk.C0424R;
import redex.C$StoreFenceHelper;

/* renamed from: X.Rye */
/* loaded from: classes11.dex */
public final class C56230Rye implements MailboxFeature.DbConnectionResolutionCallback {

    /* renamed from: $t */
    public final int f3253$t;
    public final Object A00;

    public C56230Rye(Object obj, int i) {
        this.f3253$t = i;
        this.A00 = obj;
    }

    public static C56230Rye A00(Object obj, int i) {
        return new C56230Rye(obj, i);
    }

    public static Object A01(Object obj, Object obj2) {
        C59106TiJ c59106TiJ = (C59106TiJ) ((C56230Rye) obj).A00;
        int i = c59106TiJ.A00;
        AbstractC1070851f.A03(i);
        Object[] objArr = (Object[]) MailboxTamJNI.dispatchCqlOIIIIJOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOO(79, c59106TiJ.A02, 0, c59106TiJ.A01, 0, c59106TiJ.A03, c59106TiJ.A0G, ReadOnlyMessageMetadataDataclassAdapter.INSTANCE.toNullableRawObject(c59106TiJ.A04), XmaDataclassAdapter.INSTANCE.toNullableRawObject(c59106TiJ.A05), c59106TiJ.A0F, null, null, c59106TiJ.A0A, null, null, null, null, null, null, null, null, null, null, null, c59106TiJ.A0H, c59106TiJ.A0E, null, null, null, null, null, c59106TiJ.A0B, c59106TiJ.A0C, c59106TiJ.A08, c59106TiJ.A09, null, null, null, null, null, c59106TiJ.A0D, null, null, null, null, null, obj2);
        Number number = (Number) objArr[0];
        Number number2 = (Number) objArr[1];
        Number number3 = (Number) objArr[2];
        Number number4 = (Number) objArr[3];
        AbstractC1070851f.A02(i);
        TD4 td4 = new TD4();
        td4.A00 = number;
        td4.A02 = number2;
        td4.A01 = number3;
        td4.A03 = number4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return td4;
    }

    public static Object A02(Object obj, Object obj2) {
        C59112TiP c59112TiP = (C59112TiP) ((C56230Rye) obj).A00;
        int i = c59112TiP.A01;
        AbstractC1070851f.A03(i);
        Object[] objArr = (Object[]) MailboxTamJNI.dispatchCqlOIIIJOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOZ(80, c59112TiP.A03, c59112TiP.A02, c59112TiP.A00, c59112TiP.A04, c59112TiP.A0f, c59112TiP.A0e, c59112TiP.A0H, c59112TiP.A0R, c59112TiP.A0S, c59112TiP.A0M, c59112TiP.A0L, c59112TiP.A0J, c59112TiP.A0K, null, c59112TiP.A0Q, c59112TiP.A0P, c59112TiP.A0N, c59112TiP.A0O, null, c59112TiP.A0g, c59112TiP.A0X, c59112TiP.A0W, c59112TiP.A0h, c59112TiP.A0d, c59112TiP.A0D, c59112TiP.A0C, c59112TiP.A0T, null, c59112TiP.A0a, c59112TiP.A0b, c59112TiP.A0E, c59112TiP.A0F, c59112TiP.A0U, c59112TiP.A0V, c59112TiP.A09, c59112TiP.A0A, c59112TiP.A0Y, c59112TiP.A0c, c59112TiP.A0Z, null, c59112TiP.A0G, null, XmaDataclassAdapter.INSTANCE.toNullableRawObject(c59112TiP.A06), null, null, c59112TiP.A0B, c59112TiP.A0I, c59112TiP.A0i, ReadOnlyMessageMetadataDataclassAdapter.INSTANCE.toNullableRawObject(c59112TiP.A05), obj2, false);
        Number number = (Number) objArr[0];
        Number number2 = (Number) objArr[1];
        Number number3 = (Number) objArr[2];
        Number number4 = (Number) objArr[3];
        AbstractC1070851f.A02(i);
        TD3 td3 = new TD3();
        td3.A01 = number;
        td3.A00 = number2;
        td3.A03 = number3;
        td3.A02 = number4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return td3;
    }

    public static Object A03(Object obj, Object obj2) {
        C59111TiO c59111TiO = (C59111TiO) ((C56230Rye) obj).A00;
        int i = c59111TiO.A00;
        AbstractC1070851f.A03(i);
        Object[] objArr = (Object[]) MailboxTamJNI.dispatchCqlOIIIIIJJOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOO(82, c59111TiO.A04, c59111TiO.A03, 0, c59111TiO.A01, c59111TiO.A02, c59111TiO.A05, c59111TiO.A06, c59111TiO.A0U, c59111TiO.A0T, c59111TiO.A0D, c59111TiO.A0G, null, c59111TiO.A0H, null, c59111TiO.A0V, c59111TiO.A0S, c59111TiO.A0C, c59111TiO.A0B, null, null, c59111TiO.A0W, c59111TiO.A0X, c59111TiO.A0E, c59111TiO.A0F, null, null, null, null, c59111TiO.A0R, c59111TiO.A0O, c59111TiO.A0N, c59111TiO.A0M, c59111TiO.A0Q, c59111TiO.A0P, ReadOnlyMessageMetadataDataclassAdapter.INSTANCE.toNullableRawObject(c59111TiO.A07), c59111TiO.A0I, c59111TiO.A0L, c59111TiO.A0K, c59111TiO.A0J, c59111TiO.A0A, obj2);
        Number number = (Number) objArr[0];
        Number number2 = (Number) objArr[1];
        Number number3 = (Number) objArr[2];
        Number number4 = (Number) objArr[3];
        Number number5 = (Number) objArr[4];
        AbstractC1070851f.A02(i);
        TDK tdk = new TDK();
        tdk.A01 = number;
        tdk.A00 = number2;
        tdk.A03 = number3;
        tdk.A02 = number4;
        tdk.A04 = number5;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return tdk;
    }

    public static Object A04(Object obj, Object obj2) {
        C59108TiL c59108TiL = (C59108TiL) ((C56230Rye) obj).A00;
        int i = c59108TiL.A00;
        AbstractC1070851f.A03(i);
        Object[] objArr = (Object[]) MailboxTamJNI.dispatchCqlOIIIIJJOOOOOOOOOOOOOOOOOOOOOOOOOOOOOO(78, 0, c59108TiL.A02, c59108TiL.A01, 0, c59108TiL.A03, c59108TiL.A04, c59108TiL.A0O, c59108TiL.A0N, c59108TiL.A0M, c59108TiL.A0C, c59108TiL.A0D, null, null, null, c59108TiL.A0E, null, c59108TiL.A0P, c59108TiL.A0L, c59108TiL.A09, c59108TiL.A08, null, null, c59108TiL.A0I, c59108TiL.A0J, c59108TiL.A0A, c59108TiL.A0B, null, null, null, null, c59108TiL.A0F, c59108TiL.A0K, c59108TiL.A0H, c59108TiL.A0G, c59108TiL.A07, obj2);
        Number number = (Number) objArr[0];
        Number number2 = (Number) objArr[1];
        Number number3 = (Number) objArr[2];
        Number number4 = (Number) objArr[3];
        AbstractC1070851f.A02(i);
        TD2 td2 = new TD2();
        td2.A00 = number;
        td2.A02 = number2;
        td2.A01 = number3;
        td2.A03 = number4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return td2;
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x00b8  */
    @Override // com.facebook.msys.mca.MailboxFeature.DbConnectionResolutionCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object run(Mailbox mailbox, SqliteHolder sqliteHolder) {
        int i;
        Object objDispatchCqlOJO;
        Object sk2;
        switch (this.f3253$t) {
            case 0:
                C59119TiW c59119TiW = (C59119TiW) this.A00;
                i = c59119TiW.A00;
                AbstractC1070851f.A03(i);
                objDispatchCqlOJO = MailboxTamJNI.dispatchCqlOJO(46, c59119TiW.A01, sqliteHolder);
                AbstractC1070851f.A02(i);
                return objDispatchCqlOJO;
            case 1:
                C59055ThU c59055ThU = (C59055ThU) this.A00;
                i = c59055ThU.A00;
                AbstractC1070851f.A03(i);
                objDispatchCqlOJO = MailboxTamJNI.dispatchCqlOJOO(3, c59055ThU.A01, c59055ThU.A05, sqliteHolder);
                AbstractC1070851f.A02(i);
                return objDispatchCqlOJO;
            case 2:
                C59119TiW c59119TiW2 = (C59119TiW) this.A00;
                i = c59119TiW2.A00;
                AbstractC1070851f.A03(i);
                objDispatchCqlOJO = MailboxTamJNI.dispatchCqlOJO(49, c59119TiW2.A01, sqliteHolder);
                AbstractC1070851f.A02(i);
                return objDispatchCqlOJO;
            case 3:
                S1L s1l = (S1L) this.A00;
                i = s1l.A00;
                AbstractC1070851f.A03(i);
                objDispatchCqlOJO = MailboxTamJNI.dispatchCqlOJO(53, s1l.A01, sqliteHolder);
                AbstractC1070851f.A02(i);
                return objDispatchCqlOJO;
            case 4:
                C59119TiW c59119TiW3 = (C59119TiW) this.A00;
                i = c59119TiW3.A00;
                AbstractC1070851f.A03(i);
                objDispatchCqlOJO = MailboxTamJNI.dispatchCqlOJO(54, c59119TiW3.A01, sqliteHolder);
                AbstractC1070851f.A02(i);
                return objDispatchCqlOJO;
            case 5:
                S1L s1l2 = (S1L) this.A00;
                i = s1l2.A00;
                AbstractC1070851f.A03(i);
                objDispatchCqlOJO = MailboxTamJNI.dispatchCqlOJO(55, s1l2.A01, sqliteHolder);
                AbstractC1070851f.A02(i);
                return objDispatchCqlOJO;
            case 6:
                C59052ThR c59052ThR = (C59052ThR) this.A00;
                i = c59052ThR.A00;
                AbstractC1070851f.A03(i);
                objDispatchCqlOJO = MailboxTamJNI.dispatchCqlOJOO(4, c59052ThR.A01, c59052ThR.A05, sqliteHolder);
                AbstractC1070851f.A02(i);
                return objDispatchCqlOJO;
            case 7:
                C56267RzJ c56267RzJ = (C56267RzJ) this.A00;
                i = c56267RzJ.A00;
                AbstractC1070851f.A03(i);
                objDispatchCqlOJO = MailboxTamJNI.dispatchCqlOJO(58, c56267RzJ.A01, sqliteHolder);
                AbstractC1070851f.A02(i);
                return objDispatchCqlOJO;
            case 8:
                C59008Tgf c59008Tgf = (C59008Tgf) this.A00;
                i = c59008Tgf.A00;
                AbstractC1070851f.A03(i);
                objDispatchCqlOJO = MailboxTamJNI.dispatchCqlOJO(59, c59008Tgf.A01, sqliteHolder);
                AbstractC1070851f.A02(i);
                return objDispatchCqlOJO;
            case 9:
                C59008Tgf c59008Tgf2 = (C59008Tgf) this.A00;
                i = c59008Tgf2.A00;
                AbstractC1070851f.A03(i);
                objDispatchCqlOJO = MailboxTamJNI.dispatchCqlOJO(60, c59008Tgf2.A01, sqliteHolder);
                AbstractC1070851f.A02(i);
                return objDispatchCqlOJO;
            case 10:
                S0L s0l = (S0L) this.A00;
                int i2 = s0l.A00;
                AbstractC1070851f.A03(i2);
                Object[] objArr = (Object[]) MailboxTamJNI.dispatchCqlOJJO(61, s0l.A02, s0l.A01, sqliteHolder);
                Boolean bool = (Boolean) objArr[0];
                Boolean bool2 = (Boolean) objArr[1];
                AbstractC1070851f.A02(i2);
                return new C168637uY(bool, bool2);
            case 11:
                C59119TiW c59119TiW4 = (C59119TiW) this.A00;
                i = c59119TiW4.A00;
                AbstractC1070851f.A03(i);
                objDispatchCqlOJO = MailboxTamJNI.dispatchCqlOJO(62, c59119TiW4.A01, sqliteHolder);
                AbstractC1070851f.A02(i);
                return objDispatchCqlOJO;
            case 12:
                C59075Tho c59075Tho = (C59075Tho) this.A00;
                i = c59075Tho.A01;
                AbstractC1070851f.A03(i);
                objDispatchCqlOJO = MailboxTamJNI.dispatchCqlOIJOOOOOOOOOOOOO(66, c59075Tho.A00, c59075Tho.A02, null, null, c59075Tho.A06, null, null, c59075Tho.A05, "thread_banner_dismiss", c59075Tho.A07, null, null, null, null, sqliteHolder);
                AbstractC1070851f.A02(i);
                return objDispatchCqlOJO;
            case 13:
                C56251Rz2 c56251Rz2 = (C56251Rz2) this.A00;
                i = c56251Rz2.A00;
                AbstractC1070851f.A03(i);
                objDispatchCqlOJO = MailboxTamJNI.dispatchCqlOJOO(67, c56251Rz2.A01, c56251Rz2.A04, sqliteHolder);
                AbstractC1070851f.A02(i);
                return objDispatchCqlOJO;
            case 14:
                C59055ThU c59055ThU2 = (C59055ThU) this.A00;
                i = c59055ThU2.A00;
                AbstractC1070851f.A03(i);
                objDispatchCqlOJO = MailboxTamJNI.dispatchCqlOJOO(5, c59055ThU2.A01, c59055ThU2.A05, sqliteHolder);
                AbstractC1070851f.A02(i);
                return objDispatchCqlOJO;
            case 15:
                C56251Rz2 c56251Rz22 = (C56251Rz2) this.A00;
                i = c56251Rz22.A00;
                AbstractC1070851f.A03(i);
                objDispatchCqlOJO = MailboxTamJNI.dispatchCqlOJOO(69, c56251Rz22.A01, c56251Rz22.A04, sqliteHolder);
                AbstractC1070851f.A02(i);
                return objDispatchCqlOJO;
            case 16:
                C56317S0l c56317S0l = (C56317S0l) this.A00;
                i = c56317S0l.A00;
                AbstractC1070851f.A03(i);
                objDispatchCqlOJO = MailboxTamJNI.dispatchCqlOJOO(70, c56317S0l.A01, c56317S0l.A04, sqliteHolder);
                AbstractC1070851f.A02(i);
                return objDispatchCqlOJO;
            case 17:
                C59055ThU c59055ThU3 = (C59055ThU) this.A00;
                i = c59055ThU3.A00;
                AbstractC1070851f.A03(i);
                objDispatchCqlOJO = MailboxTamJNI.dispatchCqlOJOO(6, c59055ThU3.A01, c59055ThU3.A05, sqliteHolder);
                AbstractC1070851f.A02(i);
                return objDispatchCqlOJO;
            case 18:
                return A04(this, sqliteHolder);
            case 19:
                return A01(this, sqliteHolder);
            case 20:
                return A02(this, sqliteHolder);
            case 21:
                return A03(this, sqliteHolder);
            case 22:
                C59008Tgf c59008Tgf3 = (C59008Tgf) this.A00;
                i = c59008Tgf3.A00;
                AbstractC1070851f.A03(i);
                objDispatchCqlOJO = MailboxTamJNI.dispatchCqlOJO(84, c59008Tgf3.A01, sqliteHolder);
                AbstractC1070851f.A02(i);
                return objDispatchCqlOJO;
            case 23:
                S1U s1u = (S1U) this.A00;
                i = s1u.A01;
                AbstractC1070851f.A03(i);
                objDispatchCqlOJO = MailboxTamJNI.dispatchCqlOIJO(85, s1u.A00, s1u.A02, sqliteHolder);
                AbstractC1070851f.A02(i);
                return objDispatchCqlOJO;
            case 24:
                C59038ThD c59038ThD = (C59038ThD) this.A00;
                i = c59038ThD.A01;
                AbstractC1070851f.A03(i);
                objDispatchCqlOJO = MailboxTamJNI.dispatchCqlOIIJOO(86, c59038ThD.A00, 0, c59038ThD.A02, c59038ThD.A05, sqliteHolder);
                AbstractC1070851f.A02(i);
                return objDispatchCqlOJO;
            case 25:
                C59055ThU c59055ThU4 = (C59055ThU) this.A00;
                i = c59055ThU4.A00;
                AbstractC1070851f.A03(i);
                objDispatchCqlOJO = MailboxTamJNI.dispatchCqlOJOO(7, c59055ThU4.A01, c59055ThU4.A05, sqliteHolder);
                AbstractC1070851f.A02(i);
                return objDispatchCqlOJO;
            case 26:
                C59060ThZ c59060ThZ = (C59060ThZ) this.A00;
                int i3 = c59060ThZ.A01;
                AbstractC1070851f.A03(i3);
                Object objDispatchCqlOIJJJO = MailboxTamJNI.dispatchCqlOIJJJO(94, c59060ThZ.A00, c59060ThZ.A04, c59060ThZ.A03, c59060ThZ.A02, sqliteHolder);
                AbstractC1070851f.A02(i3);
                return ECF.A0x(objDispatchCqlOIJJJO);
            case 27:
                S1L s1l3 = (S1L) this.A00;
                int i4 = s1l3.A00;
                AbstractC1070851f.A03(i4);
                CQLResultSet cQLResultSet = (CQLResultSet) MailboxTamJNI.dispatchCqlOJO(95, s1l3.A01, sqliteHolder);
                AbstractC1070851f.A02(i4);
                sk2 = cQLResultSet != null ? new SK2(cQLResultSet) : null;
                return new MailboxNullable(sk2);
            case 28:
                C59119TiW c59119TiW5 = (C59119TiW) this.A00;
                int i5 = c59119TiW5.A00;
                AbstractC1070851f.A03(i5);
                Object objDispatchCqlOJO2 = MailboxTamJNI.dispatchCqlOJO(96, c59119TiW5.A01, sqliteHolder);
                AbstractC1070851f.A02(i5);
                return ECF.A0x(objDispatchCqlOJO2);
            case 29:
                C59008Tgf c59008Tgf4 = (C59008Tgf) this.A00;
                int i6 = c59008Tgf4.A00;
                AbstractC1070851f.A03(i6);
                CQLResultSet cQLResultSet2 = (CQLResultSet) MailboxTamJNI.dispatchCqlOJO(97, c59008Tgf4.A01, sqliteHolder);
                AbstractC1070851f.A02(i6);
                if (cQLResultSet2 != null) {
                    sk2 = new SK3(cQLResultSet2);
                }
                return new MailboxNullable(sk2);
            case 30:
                C59076Thp c59076Thp = (C59076Thp) this.A00;
                return ECF.A0x(MailboxTamReportingShimJNI.dispatchCqlOIJJOOOO(1, c59076Thp.A00, c59076Thp.A02, c59076Thp.A01, c59076Thp.A06, c59076Thp.A05, c59076Thp.A07, sqliteHolder));
            case 31:
                C59083Thw c59083Thw = (C59083Thw) this.A00;
                return ECF.A0x(MailboxTamReportingShimJNI.dispatchCqlOIJJOOOOOOOO(2, c59083Thw.A00, c59083Thw.A02, c59083Thw.A01, c59083Thw.A07, null, c59083Thw.A05, null, null, c59083Thw.A06, c59083Thw.A08, sqliteHolder));
            case 32:
                C59115TiS c59115TiS = (C59115TiS) this.A00;
                return MailboxThreadBansJNI.dispatchDasmOJJO(0, c59115TiS.A01, c59115TiS.A00, sqliteHolder);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C59115TiS c59115TiS2 = (C59115TiS) this.A00;
                return MailboxThreadBansJNI.dispatchDasmOJJO(2, c59115TiS2.A01, c59115TiS2.A00, sqliteHolder);
            case 34:
                return MailboxThreadCapabilityJNI.dispatchDasmOJO(0, ((Rz1) this.A00).A00, sqliteHolder);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                CQLResultSet cQLResultSet3 = (CQLResultSet) MailboxThreadEmojiJNI.dispatchCqlOOO(2, ((S0Y) this.A00).A02, sqliteHolder);
                if (cQLResultSet3 != null) {
                    sk2 = new SK5(cQLResultSet3);
                }
                return new MailboxNullable(sk2);
            case 36:
                Th0 th0 = (Th0) this.A00;
                return MailboxThreadMembersJNI.dispatchDasmOJOOO(3, th0.A00, th0.A04, th0.A02, sqliteHolder);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                CQLResultSet cQLResultSet4 = (CQLResultSet) MailboxTopBannersJNI.dispatchCqlOO(8, sqliteHolder);
                if (cQLResultSet4 != null) {
                    sk2 = new C2YY(cQLResultSet4);
                }
                return new MailboxNullable(sk2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                CQLResultSet cQLResultSet5 = (CQLResultSet) MailboxTopBannersJNI.dispatchCqlOO(3, sqliteHolder);
                if (cQLResultSet5 != null) {
                    sk2 = new C55102dE(cQLResultSet5);
                }
                return new MailboxNullable(sk2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                CQLResultSet cQLResultSet6 = (CQLResultSet) MailboxTopBannersJNI.dispatchCqlOO(7, sqliteHolder);
                if (cQLResultSet6 != null) {
                    sk2 = new C55092dD(cQLResultSet6);
                }
                return new MailboxNullable(sk2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C59013Tgk c59013Tgk = (C59013Tgk) this.A00;
                return MailboxTranslationJNI.dispatchCqlOJOO(1, c59013Tgk.A00, c59013Tgk.A03, sqliteHolder);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                S0K s0k = (S0K) this.A00;
                return MailboxTranslationJNI.dispatchDasmOJOOO(0, s0k.A00, s0k.A04, s0k.A05, sqliteHolder);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                S0K s0k2 = (S0K) this.A00;
                return MailboxTranslationJNI.dispatchDasmOJOOO(1, s0k2.A00, s0k2.A04, s0k2.A05, sqliteHolder);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                CQLResultSet cQLResultSet7 = (CQLResultSet) MailboxTypingIndicatorJNI.dispatchCqlOJO(0, ((Rz1) this.A00).A00, sqliteHolder);
                if (cQLResultSet7 != null) {
                    sk2 = new C134156Rp(cQLResultSet7);
                }
                return new MailboxNullable(sk2);
            default:
                CQLResultSet cQLResultSet8 = (CQLResultSet) MailboxTypingIndicatorJNI.dispatchCqlOOO(1, ((Rz0) this.A00).A02, sqliteHolder);
                if (cQLResultSet8 != null) {
                    sk2 = new C6DF(cQLResultSet8);
                }
                return new MailboxNullable(sk2);
        }
    }
}

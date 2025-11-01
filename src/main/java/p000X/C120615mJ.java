package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.inboxsubtabs.plugins.subtabs.colorscheme.InboxSubTabsColorScheme;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.5mJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C120615mJ extends C1H4 {
    public int A00;
    public FbUserSession A01;
    public C57162hE A02;
    public C120595mH A03;
    public C35401fu A04;
    public C57292hS A05;
    public EnumC35341fo A06;
    public MigColorScheme A07;
    public E8T A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;

    /* JADX WARN: Removed duplicated region for block: B:16:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final C120725mb A05(InterfaceC881248q interfaceC881248q, C2JG c2jg, C2JG c2jg2) {
        EnumC120715ma enumC120715ma;
        EnumC44251wz enumC44251wz;
        int i;
        Context context = interfaceC881248q.AgU().A0C;
        C24750yX.A0C(context);
        FbUserSession fbUserSession = this.A01;
        C57292hS c57292hS = this.A05;
        int iIntValue = ((Number) c2jg.A00()).intValue();
        int iIntValue2 = ((Number) c2jg2.A00()).intValue();
        EnumC35341fo enumC35341fo = this.A06;
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(c57292hS, 2);
        List<EnumC28201Db> listA00 = ((C120585mG) C1C7.A02(null, fbUserSession, 69566)).A00(enumC35341fo);
        C120685mW c120685mW = new C120685mW();
        ArrayList arrayList = new ArrayList(AnonymousClass177.A1Q(listA00, 10));
        for (EnumC28201Db enumC28201Db : listA00) {
            EnumC28201Db enumC28201Db2 = EnumC28201Db.A07;
            BTS bts = (enumC28201Db != enumC28201Db2 || c57292hS.A00 == enumC28201Db2) ? null : new BTS(C0RG.A00, C0RG.A01, 7);
            C35701gQ c35701gQ = (C35701gQ) C272118f.A01(163937);
            if (enumC35341fo == EnumC35341fo.A0C || ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343230837958401L)) {
                i = 2132018555;
            } else {
                i = 2132023578;
                if (!c35701gQ.A05(fbUserSession)) {
                }
            }
            String string = context.getString(i);
            C24750yX.A0F(string);
            String string2 = context.getString(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36320257794916486L) ? 2132030395 : 2132022930);
            C24750yX.A0F(string2);
            String string3 = (iIntValue <= 0 || !((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343230838155012L)) ? context.getString(2132034910) : context.getString(2132034911, Integer.valueOf(iIntValue));
            C24750yX.A0F(string3);
            String string4 = (iIntValue2 <= 0 || !((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343230838155012L)) ? context.getString(2132023426) : context.getString(2132023427, Integer.valueOf(iIntValue2));
            C24750yX.A0F(string4);
            String string5 = context.getString(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36320257794982023L) ? 2132020321 : 2132019940);
            C24750yX.A0F(string5);
            String string6 = context.getString(2132024860);
            C24750yX.A0C(string6);
            String string7 = context.getString(2132025262);
            C24750yX.A0C(string7);
            String string8 = context.getString(2132025297);
            C24750yX.A0C(string8);
            String string9 = context.getString(2132025304);
            C24750yX.A0C(string9);
            String string10 = context.getString(2132025228);
            C24750yX.A0C(string10);
            String string11 = context.getString(2132031098);
            C24750yX.A0C(string11);
            String string12 = context.getString(2132031097);
            C24750yX.A0C(string12);
            switch (enumC28201Db.ordinal()) {
                case 0:
                    break;
                case 1:
                case 2:
                case 3:
                case 4:
                case 7:
                case 9:
                case 10:
                case 13:
                case 14:
                case 15:
                default:
                    throw new IllegalArgumentException("Unrecognized thread filter type");
                case 5:
                    string = string12;
                    break;
                case 6:
                    string = string11;
                    break;
                case 8:
                    string = string3;
                    break;
                case 11:
                    string = string2;
                    break;
                case 12:
                    string = string5;
                    break;
                case 16:
                    string = string6;
                    break;
                case 17:
                    string = string4;
                    break;
                case 18:
                    string = string8;
                    break;
                case 19:
                    string = string7;
                    break;
                case 20:
                    string = string9;
                    break;
                case 21:
                    string = string10;
                    break;
            }
            c120685mW.A02(bts, string);
            arrayList.add(c120685mW);
        }
        ImmutableList immutableListA00 = c120685mW.A00();
        MigColorScheme migColorScheme = this.A07;
        MigColorScheme inboxSubTabsColorScheme = new InboxSubTabsColorScheme(migColorScheme, Integer.valueOf(migColorScheme.B7K()), Integer.valueOf(migColorScheme.AwF()));
        C272118f.A01(67967);
        boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343230838089475L);
        if (!zAc4) {
            inboxSubTabsColorScheme = migColorScheme;
        }
        int i2 = this.A00;
        if (this.A0A) {
            enumC120715ma = EnumC120715ma.A02;
            enumC44251wz = EnumC44251wz.A02;
        } else {
            enumC120715ma = EnumC120715ma.A03;
            enumC44251wz = EnumC44251wz.A04;
        }
        return new C120725mb(this.A02, null, enumC44251wz, this.A03, inboxSubTabsColorScheme, enumC120715ma, this.A08, immutableListA00, i2, !this.A09, zAc4, zAc4);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C29X c29x;
        C29X c29x2;
        int i;
        C24750yX.A0G(c479229a, 0);
        C45441zC c45441zCA01 = AbstractC120625mK.A01(c479229a, Float.valueOf(-126.0f));
        C2JG c2jgA00 = C2JB.A00(c479229a, C120635mP.A00);
        C2JG c2jgA002 = C2JB.A00(c479229a, C120645mQ.A00);
        C2JG c2jgA003 = C2JB.A00(c479229a, C120655mS.A00);
        C2JI.A00(c479229a, new C186788qc(2, c2jgA002, c2jgA003, this, c2jgA00, c45441zCA01, c479229a), new Object[]{C0Es.A00});
        if (!this.A0B || this.A0C) {
            c29x = C29X.A02;
        } else {
            C29Y c29y = C29X.A02;
            c29x = new C29X(null, new C61682qx(C0RG.A0C, 0, ((C2H6) c2jgA00.A00()).A00));
        }
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4 = new C2H4(c41681s6, new ArrayList());
        C272118f.A01(67967);
        C29Y c29y2 = C29X.A02;
        C29X c29x3 = new C29X(new C29X(null, new C61672qw(C0RG.A01, 1.0f, 1)), new C61672qw(C0RG.A0C, 0.0f, 1));
        if (!this.A09) {
            C272118f.A01(67967);
            C24750yX.A0G(this.A01, 0);
            if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324140446405881L)) {
                i = (this.A0A && this.A06 != EnumC35341fo.A0C && C18N.A1X(C1CO.A08(), 36324140446012659L)) ? 49 : 48;
            }
            c29x3 = c29x3.A00(new C29X(c29x3, new C50192Ix(C0RG.A00, new C22370AkW(this, i))));
        }
        boolean z = this.A0A;
        C28u c28u = z ? C28u.FLEX_START : C28u.STRETCH;
        if (!this.A0B || this.A0C) {
            c29x2 = c29x3;
        } else {
            C120675mV c120675mV = new C120675mV(c45441zCA01, C0RG.A03);
            if (c29x3 == c29y2) {
                c29x3 = null;
            }
            c29x2 = new C29X(c29x3, c120675mV);
        }
        C41681s6 c41681s62 = c2h4.A00;
        C2H4 c2h42 = new C2H4(c41681s62, new ArrayList());
        C24750yX.A0G(this.A01, 0);
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324140446405881L)) {
            c2h42.A00(new C31973Ewd(new ViewOnClickListenerC27912DEl(c2h42, 2), AbstractC43861wL.A04, null, this.A07, AbstractC480029j.A08(c2h42, 2132032725), AbstractC480029j.A08(c2h42, 2132032724), AbstractC480029j.A08(c2h42, 2132032724), !this.A09));
        } else if (z && this.A06 != EnumC35341fo.A0C && C18N.A1X(C1CO.A08(), 36324140446012659L)) {
            C41681s6 c41681s63 = c2h42.A00;
            C2H4 c2h4A00 = C1GB.A00(c41681s63);
            c2h4A00.A00(A05(c2h4A00, c2jgA002, c2jgA003));
            c2h4A00.A00(new C79043ls(EnumC34141dR.A1K, C2JK.SIZE_32, new C49332Fj(new C22383Akj(28, c2h4A00, this)), null, null, null, EnumC84673wg.A0B, EnumC45781zm.A0J, EnumC79033lr.A04, null, this.A07, c2h4A00.A00.A0E.A0C(2132027021), !this.A09));
            c2h42.A00(C2H5.A0V(c41681s63, c2h4A00));
        } else {
            c2h42.A00(A05(c2h42, c2jgA002, c2jgA003));
        }
        c2h4.A00(C2H5.A0H(c41681s62, c2h42, c29x2, null, null, c28u, null, null, false));
        return C2H5.A0H(c41681s6, c2h4, c29x, null, null, null, null, null, false);
    }
}

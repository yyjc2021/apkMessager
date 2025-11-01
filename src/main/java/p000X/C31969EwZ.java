package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.nativepagereply.savedreplies.model.SavedReplyItem;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.EwZ */
/* loaded from: classes7.dex */
public final class C31969EwZ extends C1H4 {
    public static final Comparator A06 = new C36129HFt(3);
    public AbstractC89334Eq A00;
    public FbUserSession A01;
    public ThreadKey A02;
    public MigColorScheme A03;
    public C4H5 A04;
    public boolean A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c25084BqD;
        C24750yX.A0G(c479229a, 0);
        Object objA00 = C2J4.A00(c479229a, HJY.A00, new Object[0]);
        C27506CwL c27506CwL = (C27506CwL) C2J4.A00(c479229a, C36198HJa.A00, new Object[0]);
        FbUserSession fbUserSession = this.A01;
        Object objA002 = C2J4.A00(c479229a, new C22415AlF(this, 9), new Object[]{fbUserSession});
        C2JG c2jgA00 = C2JB.A00(c479229a, new C22415AlF(objA002, 8));
        Function0 function0A00 = AbstractC76923hg.A00(c479229a, new C22490AmU(2, objA002, c2jgA00));
        C2JG c2jgA002 = C2JB.A00(c479229a, HJZ.A00);
        Object objA003 = C2J4.A00(c479229a, new C22415AlF(c479229a, 7), new Object[0]);
        Object objA004 = C2J4.A00(c479229a, new C22415AlF(this, 10), new Object[]{this.A02});
        C2JI.A00(c479229a, new C22534AnD(14, objA003, c2jgA002, objA004, this, c479229a), new Object[]{objA004});
        C29Y c29y = C29X.A02;
        MigColorScheme migColorScheme = this.A03;
        int iBHB = migColorScheme.BHB();
        Integer num = C0RG.A00;
        C26T c26tA0P = null;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, new C61692qy(num, new C480229l(iBHB), 2));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        Object objA005 = c2jgA00.A00();
        C24750yX.A0C(objA005);
        if (!((Collection) objA005).isEmpty() && !this.A05) {
            C28u c28u = C28u.FLEX_END;
            C41681s6 c41681s62 = c2h4A00.A00;
            C2H4 c2h4A002 = C1GB.A00(c41681s62);
            C22934Au6 c22934Au6A05 = C22933Au5.A05(c2h4A002.A00);
            c22934Au6A05.A2L(AbstractC480029j.A08(c2h4A002, 2132032591));
            c22934Au6A05.A19(C2H6.A00(AbstractC480329m.A01(c2h4A002), AbstractC480029j.A05(c2h4A002, C01882._name_removed__res_0x7f190009)));
            c22934Au6A05.A2T(AbstractC480029j.A08(c2h4A002, 2132021147));
            c22934Au6A05.A2R(migColorScheme);
            c22934Au6A05.A2Q(new ViewOnClickListenerC34508Gag(objA00, this, 44));
            c2h4A002.A00(c22934Au6A05.A2N());
            c26tA0P = C2H5.A0P(c41681s62, c2h4A002, c28u);
        }
        c2h4A00.A00(c26tA0P);
        if (((AbstractCollection) c2jgA00.A00()).isEmpty()) {
            c25084BqD = new C25084BqD(new ViewOnClickListenerC34508Gag(objA00, this, 45), fbUserSession, null, migColorScheme, null, AbstractC480029j.A08(c2h4A00, 2132032586), AbstractC480029j.A08(c2h4A00, 2132032584), AbstractC480029j.A08(c2h4A00, 2132032585), false);
        } else {
            C22957AuU c22957AuUA05 = C22945AuI.A05(c2h4A00.A00);
            String str = (String) c2jgA002.A00();
            Object objA006 = c2jgA00.A00();
            C24750yX.A0C(objA006);
            List<SavedReplyItem> listA0s = AbstractC12100Xa.A0s((Iterable) objA006, A06);
            LightColorScheme.A00();
            EnumC45451zD enumC45451zD = EnumC45451zD.A03;
            int iA00 = enumC45451zD.A00();
            int iA002 = enumC45451zD.A00();
            MigColorScheme migColorScheme2 = this.A03;
            C24750yX.A0G(migColorScheme2, 0);
            C1087458v c1087458v = new C1087458v(migColorScheme2, 0, 0, iA00, iA002);
            ImmutableList.Builder builder = ImmutableList.builder();
            for (SavedReplyItem savedReplyItem : listA0s) {
                String strA00 = C34406GPw.A00(savedReplyItem.A0B, str);
                C24750yX.A0C(strA00);
                String strA08 = savedReplyItem.A0C;
                if (strA08 == null || strA08.length() == 0) {
                    strA08 = AbstractC480029j.A08(c2h4A00, 2132032592);
                }
                String str2 = null;
                LightColorScheme.A00();
                long j = savedReplyItem.A00;
                MigColorScheme migColorScheme3 = this.A03;
                Preconditions.checkNotNull(migColorScheme3);
                C57A c57a = new C57A(null, new C35587Guo(c2h4A00, savedReplyItem, this, strA00, 1), null, null, null, "android.widget.Button", 0, false, false);
                String str3 = savedReplyItem.A0A;
                if (str3 != null) {
                    str2 = str3;
                }
                LightColorScheme lightColorSchemeA00 = LightColorScheme.A00();
                LinkedList linkedListA11 = C18N.A11();
                LinkedList linkedListA112 = C18N.A11();
                LinkedList linkedListA113 = C18N.A11();
                InterfaceC163557ke interfaceC163557keA00 = C7UK.A00(c57a, migColorScheme3, str2, strA00, strA08, j);
                linkedListA112.add(DAC.A00(EnumC34141dR.A2f, C2JK.SIZE_36, new Gw6(3, c27506CwL, this, savedReplyItem), migColorScheme3, AbstractC480029j.A08(c2h4A00, 2132017761)));
                linkedListA112.add(AnonymousClass579.A00(new GwE(2, savedReplyItem, function0A00, c27506CwL, objA002, c2h4A00, this), migColorScheme3, num, AbstractC480029j.A08(c2h4A00, 2132017760)));
                InterfaceC163557ke interfaceC163557keA002 = AbstractC26535CfJ.A00(interfaceC163557keA00, null, c27506CwL, lightColorSchemeA00, num, linkedListA113, linkedListA11, linkedListA112);
                C24750yX.A0C(interfaceC163557keA002);
                builder.add((Object) interfaceC163557keA002);
                builder.add((Object) c1087458v);
            }
            C22957AuU.A07(c22957AuUA05, builder);
            AbstractC22353AkE.A1G(c22957AuUA05, migColorScheme);
            c22957AuUA05.A0K();
            c22957AuUA05.A01.A00 = this.A00;
            c22957AuUA05.A0D();
            c25084BqD = c22957AuUA05.A01;
            C24750yX.A0F(c25084BqD);
        }
        return AbstractC165607oQ.A0Y(c25084BqD, c41681s6, c2h4A00, c29xA0d);
    }
}

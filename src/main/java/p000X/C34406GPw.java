package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.nativepagereply.savedreplies.model.SavedReplyItem;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import redex.C$StoreFenceHelper;

/* renamed from: X.GPw */
/* loaded from: classes7.dex */
public final class C34406GPw {
    public static final Pattern A0H = Pattern.compile("\\{\\{(.*?)\\}\\}");
    public Context A00;
    public AbstractC89334Eq A01;
    public FbUserSession A02;
    public C4EB A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public LithoView A09;
    public LithoView A0A;
    public J3O A0B;
    public C40852JVe A0C;
    public MigColorScheme A0D;
    public String A0E;
    public Comparator A0F;
    public boolean A0G;

    public static String A00(String str, String str2) {
        Matcher matcher = A0H.matcher(str);
        while (matcher.find()) {
            String strA0k = AbstractC10760Rg.A0k("{{", matcher.group(1), "}}");
            str = (!strA0k.contentEquals("{{user_first_name}}") || str2 == null) ? str.replace(strA0k, "") : str.replace(strA0k, str2);
        }
        return str;
    }

    public static void A01(C34406GPw c34406GPw) throws Resources.NotFoundException {
        C1GB c25084BqD;
        LithoView lithoView = c34406GPw.A09;
        if (lithoView != null) {
            C41681s6 c41681s6 = lithoView.A0A;
            FbUserSession fbUserSession = c34406GPw.A02;
            ArrayList arrayListA03 = ((C34422GQo) C1C7.A04(fbUserSession, 83014)).A03();
            Collections.sort(arrayListA03, c34406GPw.A0F);
            if (arrayListA03.isEmpty()) {
                ViewOnClickListenerC34510Gai viewOnClickListenerC34510Gai = new ViewOnClickListenerC34510Gai(c34406GPw, 103);
                MigColorScheme migColorScheme = c34406GPw.A0D;
                Context context = c41681s6.A0C;
                String string = context.getResources().getString(2132032586);
                String string2 = context.getResources().getString(2132032584);
                String string3 = context.getResources().getString(2132032585);
                C18P.A1J(fbUserSession, migColorScheme);
                c25084BqD = new C25084BqD(viewOnClickListenerC34510Gai, fbUserSession, null, migColorScheme, null, string, string2, string3, false);
            } else {
                C22957AuU c22957AuUA05 = C22945AuI.A05(c41681s6);
                LightColorScheme.A00();
                EnumC45451zD enumC45451zD = EnumC45451zD.A03;
                int iA00 = enumC45451zD.A00();
                int iA002 = enumC45451zD.A00();
                MigColorScheme migColorScheme2 = c34406GPw.A0D;
                C24750yX.A0G(migColorScheme2, 0);
                C1087458v c1087458v = new C1087458v(migColorScheme2, 0, 0, iA00, iA002);
                ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                Iterator it = arrayListA03.iterator();
                while (it.hasNext()) {
                    SavedReplyItem savedReplyItem = (SavedReplyItem) it.next();
                    Context context2 = c41681s6.A0C;
                    String strA00 = A00(savedReplyItem.A0B, c34406GPw.A0E);
                    String string4 = savedReplyItem.A0C;
                    if (Platform.stringIsNullOrEmpty(string4)) {
                        string4 = context2.getString(2132032592);
                    }
                    String str = null;
                    LightColorScheme.A00();
                    long j = savedReplyItem.A00;
                    MigColorScheme migColorScheme3 = c34406GPw.A0D;
                    Preconditions.checkNotNull(migColorScheme3);
                    C57A c57a = new C57A(null, new C35587Guo(context2, c34406GPw, savedReplyItem, strA00, 0), null, null, null, "android.widget.Button", 0, false, false);
                    String str2 = savedReplyItem.A0A;
                    if (str2 != null) {
                        str = str2;
                    }
                    Integer num = C0RG.A00;
                    LightColorScheme lightColorSchemeA00 = LightColorScheme.A00();
                    LinkedList linkedListA11 = C18N.A11();
                    LinkedList linkedListA112 = C18N.A11();
                    LinkedList linkedListA113 = C18N.A11();
                    InterfaceC163557ke interfaceC163557keA00 = C7UK.A00(c57a, migColorScheme3, str, strA00, string4, j);
                    C27506CwL c27506CwL = (C27506CwL) c34406GPw.A08.get();
                    EnumC34141dR enumC34141dR = EnumC34141dR.A2f;
                    C2JK c2jk = C2JK.SIZE_36;
                    String string5 = context2.getString(2132017761);
                    linkedListA112.add(DAC.A00(enumC34141dR, c2jk, new GwI(c34406GPw, savedReplyItem, 5), c34406GPw.A0D, string5));
                    linkedListA112.add(AnonymousClass579.A00(new Gw6(2, context2, savedReplyItem, c34406GPw), c34406GPw.A0D, num, context2.getString(2132017760)));
                    builderA0x.add((Object) AbstractC26535CfJ.A00(interfaceC163557keA00, null, c27506CwL, lightColorSchemeA00, num, linkedListA113, linkedListA11, linkedListA112));
                    builderA0x.add((Object) c1087458v);
                }
                c22957AuUA05.A2O(builderA0x.build());
                AbstractC22353AkE.A1G(c22957AuUA05, c34406GPw.A0D);
                c22957AuUA05.A01.A00 = c34406GPw.A01;
                c22957AuUA05.A0K();
                c22957AuUA05.A0D();
                c25084BqD = c22957AuUA05.A01;
            }
            lithoView.A10(c25084BqD);
            LithoView lithoView2 = c34406GPw.A0A;
            if (lithoView2 != null) {
                FbUserSession fbUserSession2 = c34406GPw.A02;
                if (((C34422GQo) C1C7.A04(fbUserSession2, 83014)).A03().isEmpty()) {
                    lithoView2.setVisibility(8);
                    return;
                }
                if (C18N.A1X(C1CO.A08(), 36315245567878740L)) {
                    lithoView2.setVisibility(0);
                    if (lithoView2.getChildCount() == 0) {
                        ((C34419GQl) c34406GPw.A07.get()).A05(fbUserSession2);
                        C41681s6 c41681s62 = lithoView2.A0A;
                        Resources resourcesA09 = AbstractC165607oQ.A09(c41681s62);
                        int dimensionPixelSize = resourcesA09.getDimensionPixelSize(C01882._name_removed__res_0x7f190009);
                        C26u c26uA01 = C26D.A01(c41681s62, null, 0);
                        c26uA01.A2R(C28u.FLEX_END);
                        C22934Au6 c22934Au6A05 = C22933Au5.A05(c41681s62);
                        c22934Au6A05.A2L("");
                        c22934Au6A05.A19(dimensionPixelSize);
                        c22934Au6A05.A2T(resourcesA09.getString(2132021147));
                        c22934Au6A05.A2R(c34406GPw.A0D);
                        c22934Au6A05.A2Q(new ViewOnClickListenerC34510Gai(c34406GPw, 102));
                        lithoView2.A10(AbstractC165607oQ.A0X(c26uA01, c22934Au6A05.A2N()));
                        J3O j3o = new J3O();
                        j3o.A01 = lithoView2;
                        j3o.A00 = dimensionPixelSize;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c34406GPw.A0B = j3o;
                    }
                }
            }
        }
    }
}

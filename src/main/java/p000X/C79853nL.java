package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;

/* renamed from: X.3nL */
/* loaded from: classes3.dex */
public final class C79853nL extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C77743jK A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C77823jT A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    public C79853nL() {
        super("InboxUnitFolderSnippet");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        int i;
        String strA06;
        FbUserSession fbUserSession = this.A00;
        C77743jK c77743jK = this.A01;
        C77823jT c77823jT = this.A02;
        MigColorScheme migColorScheme = this.A03;
        ThreadSummary threadSummary = (ThreadSummary) c41681s6.A0L(ThreadSummary.class);
        C53122Yn c53122Yn = (C53122Yn) c41681s6.A0L(C53122Yn.class);
        EnumC35341fo enumC35341fo = (EnumC35341fo) c41681s6.A0L(EnumC35341fo.class);
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(c77743jK, 2);
        C24750yX.A0G(c77823jT, 3);
        C24750yX.A0G(migColorScheme, 4);
        C24750yX.A0G(threadSummary, 5);
        C24750yX.A0G(c53122Yn, 6);
        C24750yX.A0G(enumC35341fo, 7);
        Context context = c41681s6.A0C;
        C24750yX.A0C(context);
        Object value = new C2V8(context, fbUserSession, enumC35341fo).A00.getValue();
        C24750yX.A0C(value);
        CharSequence charSequenceBJq = ((C2VB) value).A00.A00.BJq(C2TA.A01, threadSummary);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        String strA0Q = c77743jK.A04;
        if (strA0Q == null || strA0Q.length() == 0) {
            ImmutableList immutableList = c77743jK.A03;
            if (immutableList.isEmpty()) {
                strA0Q = c41681s6.A0P(2132034185);
            } else if (c77743jK.A01 == EnumC77733jJ.A04) {
                strA0Q = context.getResources().getQuantityString(R.plurals._name_removed__res_0x7f12010b, immutableList.size(), AnonymousClass001.A1Z(immutableList.size()));
            } else {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 115408);
                C4GG c4ggA0e = C18N.A0e(immutableList);
                while (c4ggA0e.hasNext()) {
                    ThreadSummary threadSummary2 = (ThreadSummary) c4ggA0e.next();
                    ParticipantInfo participantInfo = threadSummary2.A0e;
                    if (participantInfo != null && (strA06 = ((C183868ky) c273418wA02.A00.get()).A06(participantInfo, threadSummary2.A0i)) != null) {
                        arrayListA0t.add(strA06);
                        if (arrayListA0t.size() >= 3) {
                            break;
                        }
                    }
                }
                ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0t);
                C24750yX.A0C(immutableListCopyOf);
                if (immutableListCopyOf.size() > 2) {
                    i = 2132034187;
                } else if (immutableListCopyOf.size() > 1) {
                    i = 2132034188;
                } else {
                    strA0Q = immutableListCopyOf.size() > 0 ? c41681s6.A0Q(2132034186, immutableListCopyOf.get(0)) : c41681s6.A0P(2132034189);
                }
                strA0Q = c41681s6.A0Q(i, immutableListCopyOf.get(0), immutableListCopyOf.get(1));
            }
        }
        C29T c29t = c53122Yn.A06;
        C29V c29v = c53122Yn.A02;
        C2ZG c2zgA05 = C2ZF.A05(c41681s6);
        c2zgA05.A2P(fbUserSession);
        if (strA0Q == null) {
            throw AnonymousClass001.A0O();
        }
        c2zgA05.A2T(strA0Q);
        c2zgA05.A2Q(c29v);
        c2zgA05.A2R(c29t);
        c2zgA05.A2S(migColorScheme);
        anonymousClass273A01.A2P(c2zgA05.A2N());
        anonymousClass273A01.A2P((charSequenceBJq == null || charSequenceBJq.length() == 0) ? null : new C2ZL(fbUserSession, AbstractC79883nO.A00().A00, c53122Yn.A03, c53122Yn.A07, migColorScheme, charSequenceBJq, false));
        anonymousClass273A01.A1s(AnonymousClass277.TOP, EnumC45451zD.A09.A00());
        return anonymousClass273A01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, this.A00, this.A02, this.A01};
    }
}

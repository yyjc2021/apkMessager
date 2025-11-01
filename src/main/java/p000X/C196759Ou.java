package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessengerCallLogProperties;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;

/* renamed from: X.9Ou, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C196759Ou extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC22305AjS A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Message A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C199929cm A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A04;

    public C196759Ou() {
        super("GroupCallAdminMsgXMAComponent");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x006e  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        int i;
        AnonymousClass834 anonymousClass834A01;
        String str;
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A04;
        Object obj = this.A01;
        C199929cm c199929cm = this.A03;
        Message message = this.A02;
        C24750yX.A0G(c41681s6, 0);
        C18Q.A0J(1, fbUserSession, migColorScheme, obj, c199929cm);
        C24750yX.A0G(message, 5);
        AbstractC272018e.A05(69495);
        C205949pp c205949pp = (C205949pp) AbstractC272018e.A05(69494);
        C2VJ c2vj = (C2VJ) C28231Dh.A01(C41681s6.A00(c41681s6), 68519);
        C208569vd c208569vd = (C208569vd) AbstractC272018e.A05(69497);
        ThreadKey threadKey = message.A0V;
        if (threadKey != null) {
            MessengerCallLogProperties messengerCallLogProperties = c199929cm.A01;
            C24750yX.A0G(messengerCallLogProperties, 0);
            String str2 = "NONE";
            String str3 = messengerCallLogProperties.A07;
            if (AbstractC29281Ij.A0B(str3, C18M.A00(1374))) {
                str2 = "JOIN";
            } else if (AbstractC29281Ij.A0B(str3, C18M.A00(449))) {
                str2 = "CALL_AGAIN";
            }
            if (str2.equals("NONE")) {
                anonymousClass834A01 = null;
            } else {
                ImmutableList immutableListM412of = ImmutableList.m412of((Object) "JOIN", (Object) "CALL_AGAIN");
                C24750yX.A0C(immutableListM412of);
                if (immutableListM412of.contains(str2)) {
                    if (str2.equals("JOIN")) {
                        i = 2132035194;
                    } else {
                        if (!str2.equals("CALL_AGAIN")) {
                            throw AnonymousClass001.A0P("CTA not found");
                        }
                        i = 2132035415;
                    }
                    anonymousClass834A01 = AnonymousClass833.A01(new C21261AEq(fbUserSession, messengerCallLogProperties, threadKey, c205949pp, migColorScheme, str2), c41681s6.A0P(i));
                } else {
                    str = "group cta type not supported";
                }
            }
            AnonymousClass837 anonymousClass837A05 = AnonymousClass835.A05(c41681s6);
            anonymousClass837A05.A2R(migColorScheme);
            String strA0q = ((HT4) obj).A0q();
            AnonymousClass835 anonymousClass835 = anonymousClass837A05.A01;
            anonymousClass835.A0P = strA0q;
            anonymousClass835.A0O = C2VJ.A01(c2vj, c199929cm.A00, true);
            c208569vd.A00();
            anonymousClass835.A0F = null;
            anonymousClass835.A0V = anonymousClass834A01 == null ? ImmutableList.m411of((Object) anonymousClass834A01) : null;
            return anonymousClass837A05.A2N();
        }
        str = "null thread key";
        C18960nH.A0G("GroupCallAdminMsgXMAComponentSpec", str);
        anonymousClass834A01 = null;
        AnonymousClass837 anonymousClass837A052 = AnonymousClass835.A05(c41681s6);
        anonymousClass837A052.A2R(migColorScheme);
        String strA0q2 = ((HT4) obj).A0q();
        AnonymousClass835 anonymousClass8352 = anonymousClass837A052.A01;
        anonymousClass8352.A0P = strA0q2;
        anonymousClass8352.A0O = C2VJ.A01(c2vj, c199929cm.A00, true);
        c208569vd.A00();
        anonymousClass8352.A0F = null;
        anonymousClass8352.A0V = anonymousClass834A01 == null ? ImmutableList.m411of((Object) anonymousClass834A01) : null;
        return anonymousClass837A052.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A04, this.A00, this.A02, this.A03, this.A01};
    }
}

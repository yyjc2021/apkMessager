package p000X;

import android.net.Uri;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import java.util.LinkedHashMap;

/* renamed from: X.7UJ, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C7UJ {
    public static final Message A00(ThreadKey threadKey, C113955Wf c113955Wf) {
        Boolean boolValueOf;
        String string;
        String str;
        Uri uri;
        InterfaceC1519178w interfaceC1519178w = c113955Wf.A04;
        ParticipantInfo participantInfo = null;
        String string2 = (!(interfaceC1519178w instanceof C130906Du) || (uri = ((C130906Du) interfaceC1519178w).A00) == null) ? null : uri.toString();
        C64Z c64zA00 = C118265hN.A00();
        AbstractC93754aD.A1C(c64zA00, C6GL.A0e);
        c64zA00.setString("title", c113955Wf.A0E);
        c64zA00.setString("subtitle", c113955Wf.A0D);
        c64zA00.setString("url", string2);
        C118265hN c118265hNA03 = c64zA00.A03();
        C64Z c64zA002 = C6GM.A00();
        c64zA002.setTree("story_attachment", (Tree) c118265hNA03);
        C6GM c6gmA04 = c64zA002.A04();
        C24750yX.A0C(c6gmA04);
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        C186368ps c186368ps = (C186368ps) c113955Wf.B09(C139836gZ.A00);
        if (c186368ps != null && (str = c186368ps.A00) != null) {
            linkedHashMapA10.put(C139836gZ.class.getName(), str);
        }
        C186228pe c186228pe = (C186228pe) c113955Wf.B09(C1295168c.A00);
        if (c186228pe != null && (string = Integer.valueOf(c186228pe.A00).toString()) != null) {
            linkedHashMapA10.put(C1295168c.class.getName(), string);
        }
        C186248pg c186248pg = (C186248pg) c113955Wf.B09(C139846ga.A00);
        if (c186248pg != null && (boolValueOf = Boolean.valueOf(c186248pg.A00)) != null) {
            AbstractC93734aB.A1S(boolValueOf, "XmaIsFBContentForLoggingMetadataKey", linkedHashMapA10);
        }
        if (c113955Wf.B09(AnonymousClass690.A00) != null) {
            linkedHashMapA10.put(AnonymousClass690.class.getName(), "true");
        }
        C5QF c5qf = new C5QF();
        c5qf.A0D(((AbstractC187088rA) c113955Wf).A08);
        c5qf.A0V = threadKey;
        c5qf.A02(c6gmA04);
        C5W0 c5w0 = ((AbstractC187088rA) c113955Wf).A05;
        UserKey userKey = c5w0.A03;
        if (userKey != null) {
            AbstractC40221pF abstractC40221pF = ParticipantInfo.A0R;
            C1CP c1cp = new C1CP();
            EnumC27841Bf enumC27841Bf = userKey.type;
            if (enumC27841Bf == null) {
                throw C18N.A0j();
            }
            c1cp.A01(enumC27841Bf, c5w0.A06);
            c1cp.A0S = new Name(c5w0.A07);
            participantInfo = new ParticipantInfo(new User(c1cp));
        }
        c5qf.A0L = participantInfo;
        c5qf.A0J(C05A.A0A(linkedHashMapA10));
        return AbstractC93734aB.A0g(c5qf);
    }
}

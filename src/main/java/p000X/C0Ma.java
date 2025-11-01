package p000X;

import java.util.List;

/* renamed from: X.0Ma, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0Ma {
    public C0JZ A00;

    public void A08(AnonymousClass088 anonymousClass088, String str) {
        this.A00.A5q(anonymousClass088, str);
    }

    public void A09(AbstractC09640Lv abstractC09640Lv, String str) {
        this.A00.A7h(abstractC09640Lv, str);
    }

    public void A0A(String str, Boolean bool) {
        this.A00.A5N(str, bool);
    }

    public void A0B(String str, Long l) {
        this.A00.A6X(str, l);
    }

    public void A0C(String str, String str2) {
        this.A00.A7f(str, str2);
    }

    public void A0D(String str, List list) {
        this.A00.A7u(str, list);
    }

    public void Beo() {
        this.A00.Beo();
    }

    public static void A00(C0Ma c0Ma, C261513z c261513z, Object obj) {
        c0Ma.A0C("connection_state", obj.toString());
        c0Ma.A0C("client_type", c261513z.A0B);
    }
}

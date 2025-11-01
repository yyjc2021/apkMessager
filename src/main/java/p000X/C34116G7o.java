package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.google.common.collect.ImmutableList;
import java.util.Map;

/* renamed from: X.G7o, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34116G7o {
    public final /* synthetic */ F0B A00;

    public C34116G7o(F0B f0b) {
        this.A00 = f0b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00(String str, boolean z) {
        F0B f0b;
        Map map;
        int iIndexOf;
        Map map2;
        LithoView lithoView;
        String str2;
        C24750yX.A0G(str, 0);
        if (z) {
            FbUserSession fbUserSession = this.A00.A01;
            if (fbUserSession == null) {
                str2 = "fbUserSession";
            } else {
                C34221GDe c34221GDe = (C34221GDe) C1C7.A05(fbUserSession, 99744);
                if (c34221GDe.A04 != null && c34221GDe.A05 == null) {
                    C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "graph_contact_manager_tap_index");
                    String str3 = c34221GDe.A04;
                    if (c62112rgA0A.isSampled() && str3 != null) {
                        AbstractC93734aB.A1L(c62112rgA0A, str3);
                        c62112rgA0A.A7f("index_char", str);
                        c62112rgA0A.Beo();
                    }
                }
                f0b = this.A00;
                map = f0b.A0O;
                if (map != null) {
                    iIndexOf = f0b.A0N.indexOf(str) + 1;
                    Object obj = f0b.A0N.get(iIndexOf);
                    while (iIndexOf < f0b.A0N.size()) {
                        iIndexOf++;
                    }
                    if (iIndexOf >= f0b.A0N.size()) {
                    }
                    f0b.A0J = str;
                    lithoView = f0b.A05;
                    if (lithoView != null) {
                    }
                } else {
                    iIndexOf = f0b.A0N.indexOf(str) + 1;
                    Object obj2 = f0b.A0N.get(iIndexOf);
                    while (iIndexOf < f0b.A0N.size()) {
                    }
                    if (iIndexOf >= f0b.A0N.size()) {
                    }
                    f0b.A0J = str;
                    lithoView = f0b.A05;
                    if (lithoView != null) {
                    }
                }
            }
        } else {
            f0b = this.A00;
            map = f0b.A0O;
            if ((map != null || !map.containsKey(str)) && f0b.A0I.size() != 0) {
                iIndexOf = f0b.A0N.indexOf(str) + 1;
                Object obj22 = f0b.A0N.get(iIndexOf);
                while (iIndexOf < f0b.A0N.size() && (map2 = f0b.A0O) != null && !map2.containsKey(obj22)) {
                    iIndexOf++;
                }
                if (iIndexOf >= f0b.A0N.size()) {
                    ImmutableList immutableList = f0b.A0I;
                    E e = immutableList.get(ECF.A06(immutableList));
                    C24750yX.A0K(e, "null cannot be cast to non-null type com.facebook.messaging.graph.contactmanagement.listitem.ContactListItem");
                    String str4 = ((C1088159c) e).A01;
                    if (str4 != null) {
                        str = str4;
                    }
                } else {
                    str = C18N.A0w(f0b.A0N, iIndexOf);
                }
            }
            f0b.A0J = str;
            lithoView = f0b.A05;
            if (lithoView != null) {
                lithoView.post(f0b.A0e);
                return;
            }
            str2 = "contactsListView";
        }
        C24750yX.A0O(str2);
        throw C0RU.createAndThrow();
    }
}

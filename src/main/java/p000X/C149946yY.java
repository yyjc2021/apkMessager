package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadview.model.groupedmessages.GroupedMessageForwardMetadata;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.6yY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C149946yY implements InterfaceC30102E8o {
    public final C273418w A01;
    public final FbUserSession A03;
    public final C273418w A02 = C273318u.A00(69377);
    public final C273418w A00 = C273518x.A00(68224);

    public C149946yY(FbUserSession fbUserSession, Context context) {
        this.A03 = fbUserSession;
        this.A01 = C27791Ba.A00(context, 69572);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00fd  */
    /* JADX WARN: Type inference failed for: r2v8, types: [X.6yf] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v5, types: [com.google.common.collect.ImmutableList] */
    /* JADX WARN: Type inference failed for: r9v0, types: [boolean] */
    @Override // p000X.InterfaceC30102E8o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Message A4r(ThreadKey threadKey, InterfaceC164647mX interfaceC164647mX) {
        ?? A0t;
        C186378pt c186378pt;
        String string;
        GroupedMessageForwardMetadata groupedMessageForwardMetadata;
        String string2;
        String str;
        List list;
        ?? A0V = C24750yX.A0V(interfaceC164647mX, threadKey);
        boolean z = interfaceC164647mX instanceof C5WZ;
        if (z || (interfaceC164647mX instanceof C6BU)) {
            AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
            if (abstractC187088rA instanceof C5WZ) {
                A0t = ((C5WZ) interfaceC164647mX).A01;
            } else {
                if (!(abstractC187088rA instanceof C6BU)) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("Received unexpected non-photo message type: ");
                    sbA0k.append(interfaceC164647mX);
                    throw AnonymousClass001.A0P(AnonymousClass001.A0g(sbA0k, ' '));
                }
                ImmutableList immutableList = ((C7MC) interfaceC164647mX).A00;
                A0t = AnonymousClass001.A0t();
                Iterator it = immutableList.iterator();
                while (it.hasNext()) {
                    Photo photoA08 = ((C5WZ) it.next()).A08();
                    if (photoA08 != null) {
                        A0t.add(photoA08);
                    }
                }
            }
            List<Photo> list2 = (List) A0t;
            if (list2.size() > A0V) {
                String strA00 = abstractC187088rA.A0A;
                if (strA00 == null) {
                    strA00 = C51X.A00(this.A00);
                }
                ImmutableList.Builder builder = ImmutableList.builder();
                for (Photo photo : list2) {
                    C5VS c5vsA00 = C5VS.A00();
                    c5vsA00.A08(((C150016yf) C273418w.A0D(this.A02)).A00(this.A03, photo, A0V));
                    c5vsA00.A02();
                    c5vsA00.A0K = threadKey;
                    c5vsA00.A0z = strA00;
                    builder.add((Object) AbstractC93734aB.A0p(c5vsA00));
                }
                ImmutableList immutableListA01 = C1C4.A01(builder);
                boolean z2 = true;
                if (z) {
                    C5WZ c5wz = (C5WZ) interfaceC164647mX;
                    GroupedMessageForwardMetadata groupedMessageForwardMetadata2 = (GroupedMessageForwardMetadata) c5wz.B09(C130796Dj.A00);
                    if (groupedMessageForwardMetadata2 == null || (list = groupedMessageForwardMetadata2.A01) == null || list.size() != c5wz.A01.size()) {
                        z2 = false;
                    }
                } else if (!(interfaceC164647mX instanceof C6BU) || (c186378pt = (C186378pt) abstractC187088rA.B09(C130806Dk.A00)) == null || c186378pt.A01 == null) {
                }
                String str2 = "";
                if (!z2) {
                    A6P a6p = (A6P) C273418w.A0D(this.A01);
                    FbUserSession fbUserSession = this.A03;
                    C17700kr c17700kr = C17700kr.A00;
                    CharSequence charSequenceA00 = AbstractC156447Ve.A00(interfaceC164647mX);
                    if (charSequenceA00 != null && (string = charSequenceA00.toString()) != null) {
                        str2 = string;
                    }
                    return a6p.A0F(fbUserSession, null, threadKey, null, ImmutableList.m410of(), strA00, str2, c17700kr, immutableListA01, RegularImmutableMap.A03, 0L);
                }
                if (interfaceC164647mX instanceof C6BU) {
                    C7MC c7mc = (C7MC) interfaceC164647mX;
                    C186378pt c186378pt2 = (C186378pt) c7mc.B09(C130806Dk.A00);
                    if (c186378pt2 == null || (str = c186378pt2.A01) == null) {
                        groupedMessageForwardMetadata = null;
                    } else {
                        ImmutableList immutableList2 = c7mc.A00;
                        ArrayList arrayListA1S = AnonymousClass177.A1S(immutableList2);
                        Iterator it2 = immutableList2.iterator();
                        while (it2.hasNext()) {
                            arrayListA1S.add(((AbstractC187088rA) it2.next()).A08);
                        }
                        ArrayList arrayListA1S2 = AnonymousClass177.A1S(immutableList2);
                        Iterator it3 = immutableList2.iterator();
                        while (it3.hasNext()) {
                            C18N.A1R(arrayListA1S2, ((AbstractC187088rA) it3.next()).A02);
                        }
                        groupedMessageForwardMetadata = new GroupedMessageForwardMetadata(str, arrayListA1S, arrayListA1S2);
                    }
                } else {
                    groupedMessageForwardMetadata = (GroupedMessageForwardMetadata) abstractC187088rA.B09(C130796Dj.A00);
                }
                A6P a6p2 = (A6P) C273418w.A0D(this.A01);
                FbUserSession fbUserSession2 = this.A03;
                CharSequence charSequenceA002 = AbstractC156447Ve.A00(interfaceC164647mX);
                if (charSequenceA002 != null && (string2 = charSequenceA002.toString()) != null) {
                    str2 = string2;
                }
                ImmutableMap immutableMap = RegularImmutableMap.A03;
                String strA0Z = AbstractC10760Rg.A0Z("sent.", strA00);
                C5QF c5qfA05 = A6P.A05(fbUserSession2, threadKey, a6p2, strA00, 0L);
                c5qfA05.A0D(strA0Z);
                C5QF.A00(c5qfA05, str2);
                c5qfA05.A0S = null;
                c5qfA05.A0g = null;
                c5qfA05.A0J(immutableMap);
                c5qfA05.A0q = groupedMessageForwardMetadata;
                c5qfA05.A0H(immutableListA01);
                return AbstractC93734aB.A0g(c5qfA05);
            }
        }
        return null;
    }
}

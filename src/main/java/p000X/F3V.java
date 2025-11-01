package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.google.common.collect.ImmutableList;
import java.util.Comparator;
import java.util.LinkedList;
import kotlin.enums.EnumEntries;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class F3V extends AbstractC33891Fxg implements HQE, InterfaceC36275HMb {
    public static final Comparator A0B;
    public G9E A00;
    public String A01;
    public final Context A02;
    public final FbUserSession A03;
    public final C0M4 A04;
    public final C2B8 A05;
    public final C0M4 A06;
    public final C0M4 A07;
    public final C0M4 A08;
    public final C0M4 A09;
    public final InterfaceC12750aj A0A;

    static {
        C35413Grd c35413Grd = C35413Grd.A00;
        C36119HFj c36119HFj = new C36119HFj();
        c36119HFj.A00 = c35413Grd;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A0B = c36119HFj;
    }

    public F3V(Context context, FbUserSession fbUserSession, C2B8 c2b8) {
        Long l;
        super(context, fbUserSession, c2b8);
        this.A0A = new C056602h(EGU.A00(this, 13));
        this.A02 = context;
        this.A03 = fbUserSession;
        this.A04 = C271818c.A00(66086);
        this.A07 = AbstractC22352AkD.A0J(context, 49319);
        this.A08 = AbstractC22352AkD.A0J(context, 98554);
        this.A06 = AbstractC22352AkD.A0J(context, 164290);
        this.A09 = AbstractC22352AkD.A0J(context, 148019);
        this.A05 = c2b8;
        if ((c2b8 == C2B8.A0S || c2b8 == C2B8.A0W) && (l = ((C5TV) C1C7.A02(context, fbUserSession, 49281)).A0G.A02) != null) {
            this.A01 = l.toString();
        }
        G9E g9e = (G9E) C1C7.A02(context, fbUserSession, 99198);
        this.A00 = g9e;
        g9e.A01.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:132:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01a5  */
    @Override // p000X.HQE
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ImmutableList BAs(G65 g65, String str) {
        G9E g9e;
        ImmutableList immutableListA0d;
        G9E g9e2;
        G9E g9e3;
        int iA00;
        int i;
        String str2 = g65 != null ? g65.A04 : "";
        C2B8 c2b8 = this.A05;
        if (c2b8 != null && g65 != null && c2b8.equals(C2B8.A0S) && (i = g65.A00) != AbstractC33070FjS.A00(C0RG.A04) && i != AbstractC33070FjS.A00(C0RG.A09)) {
            return ImmutableList.m410of();
        }
        C31768EsK c31768EsK = null;
        try {
            String str3 = this.A01;
            if (str3 != null) {
                ClientDataSourceIdentifier clientDataSourceIdentifier = ClientDataSourceIdentifier.A0F;
                if (str != null && (g9e3 = this.A00) != null) {
                    if (g65 == null || (iA00 = g65.A00) == -1) {
                        iA00 = c2b8.A00();
                    }
                    C31768EsK c31768EsK2 = new C31768EsK(clientDataSourceIdentifier, str3, str2, AbstractC34258GFc.A00(iA00), AnonymousClass001.A0t(), str.length(), 0, false);
                    try {
                        C24750yX.A0G(str2, 0);
                        g9e3.A01.put(str2, c31768EsK2);
                        g9e3.A00(c31768EsK2, "search started");
                        c31768EsK = c31768EsK2;
                    } catch (Throwable th) {
                        th = th;
                        c31768EsK = c31768EsK2;
                        if (this.A01 != null) {
                        }
                    }
                }
            }
            if (!AbstractC29281Ij.A09(str)) {
                ImmutableList immutableListA00 = ((C35321Gq3) this.A0A.get()).A00(g65, str);
                if (c2b8.equals(C2B8.A02)) {
                    String str4 = ((FbUserSessionImpl) this.A03).A00;
                    ImmutableList.Builder builder = ImmutableList.builder();
                    C4GG it = immutableListA00.iterator();
                    while (it.hasNext()) {
                        C30246EEu c30246EEu = (C30246EEu) it.next();
                        if (!str4.equals(c30246EEu.A08(EF0.A00))) {
                            builder.add((Object) c30246EEu);
                        }
                    }
                    immutableListA00 = builder.build();
                }
                if (c31768EsK != null) {
                    c31768EsK.A00 = immutableListA00.size();
                }
                this.A06.get();
                EnumC36231hP enumC36231hP = EnumC36231hP.A08;
                C0M4 c0m4 = this.A07;
                AnonymousClass649 anonymousClass649 = (AnonymousClass649) c0m4.get();
                synchronized (anonymousClass649) {
                    anonymousClass649.A00 = c31768EsK;
                }
                ImmutableList immutableList = AnonymousClass649.A00(this.A03, F0A.A00, (AnonymousClass649) c0m4.get(), enumC36231hP, A0B, immutableListA00).A00;
                this.A09.get();
                C24750yX.A0G(immutableList, 1);
                LinkedList linkedListA11 = C18N.A11();
                LinkedList linkedListA112 = C18N.A11();
                LinkedList linkedListA113 = C18N.A11();
                int i2 = 3;
                C7MU c7muListIterator = immutableList.listIterator();
                while (c7muListIterator.hasNext() && i2 > 0) {
                    C30246EEu c30246EEu2 = (C30246EEu) c7muListIterator.next();
                    EnumEntries enumEntries = ClientDataSourceIdentifier.A01;
                    DataSourceIdentifier dataSourceIdentifier = c30246EEu2.A07;
                    C24750yX.A0B(dataSourceIdentifier);
                    if (!(dataSourceIdentifier instanceof ClientDataSourceIdentifier) || dataSourceIdentifier == ClientDataSourceIdentifier.A0g || dataSourceIdentifier == ClientDataSourceIdentifier.A0o) {
                        linkedListA112.addLast(c30246EEu2);
                    } else {
                        linkedListA11.addLast(c30246EEu2);
                        i2--;
                    }
                }
                linkedListA113.addAll(linkedListA11);
                linkedListA113.addAll(linkedListA112);
                while (c7muListIterator.hasNext()) {
                    linkedListA113.addLast(c7muListIterator.next());
                }
                immutableListA0d = C18N.A0d(linkedListA113);
                if (!c2b8.equals(C2B8.A08)) {
                    this.A08.get();
                    ImmutableList.Builder builder2 = ImmutableList.builder();
                    C4GG it2 = immutableListA0d.iterator();
                    int i3 = 0;
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        if (i3 < 10) {
                            builder2.add(next);
                            i3++;
                        }
                    }
                    immutableListA0d = builder2.build();
                    if (!immutableListA0d.isEmpty()) {
                        if (c31768EsK == null) {
                            return immutableListA0d;
                        }
                        ((C30246EEu) C18N.A0p(immutableListA0d)).A01 = c31768EsK;
                    }
                }
                if (this.A01 != null) {
                    return immutableListA0d;
                }
                EnumEntries enumEntries2 = ClientDataSourceIdentifier.A01;
                if (str == null || (g9e2 = this.A00) == null) {
                    return immutableListA0d;
                }
                g9e2.A00(c31768EsK, "search ended");
                return immutableListA0d;
            }
            immutableListA0d = ImmutableList.m410of();
            if (c31768EsK == null) {
                return immutableListA0d;
            }
            if (this.A01 != null) {
            }
        } catch (Throwable th2) {
            th = th2;
            if (c31768EsK == null) {
                throw th;
            }
            if (this.A01 != null) {
                throw th;
            }
            EnumEntries enumEntries3 = ClientDataSourceIdentifier.A01;
            if (str == null || (g9e = this.A00) == null) {
                throw th;
            }
            g9e.A00(c31768EsK, "search ended");
            throw th;
        }
    }

    @Override // p000X.HQE
    public DataSourceIdentifier Aie() {
        return ClientDataSourceIdentifier.A0F;
    }

    @Override // p000X.InterfaceC36275HMb
    public void D4X(String str) {
        if (AbstractC29281Ij.A0B(str, this.A01)) {
            return;
        }
        this.A01 = str;
    }

    @Override // p000X.HQE
    public String getFriendlyName() {
        return "LocalAllContactsSearchItemDataSource";
    }
}

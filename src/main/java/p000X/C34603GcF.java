package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.GcF */
/* loaded from: classes7.dex */
public final class C34603GcF implements OXY {
    public final C273418w A00 = C273518x.A00(98504);

    public static final void A00(ImmutableMap immutableMap, StringBuilder sb) {
        Iterator itA15 = ECH.A15(immutableMap);
        while (itA15.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA15);
            String strA0j = AnonymousClass001.A0j(entryA13);
            Object value = entryA13.getValue();
            sb.append("    ");
            sb.append(strA0j);
            sb.append(" : ");
            sb.append(value);
            sb.append("\n");
        }
    }

    @Override // p000X.OXY
    public ImmutableMap And(FbUserSession fbUserSession) {
        C117765gH c117765gH;
        ImmutableMap immutableMapCopyOf;
        ImmutableMap immutableMapCopyOf2;
        C0M4 c0m4 = this.A00.A00;
        C117755gG c117755gG = (C117755gG) c0m4.get();
        synchronized (c117755gG) {
            c117765gH = c117755gG.A00;
        }
        C117755gG c117755gG2 = (C117755gG) c0m4.get();
        synchronized (c117755gG2) {
            immutableMapCopyOf = ImmutableMap.copyOf(c117755gG2.A03);
            C24750yX.A0C(immutableMapCopyOf);
        }
        C117755gG c117755gG3 = (C117755gG) c0m4.get();
        synchronized (c117755gG3) {
            immutableMapCopyOf2 = ImmutableMap.copyOf(c117755gG3.A02);
            C24750yX.A0C(immutableMapCopyOf2);
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append('\n');
        if (c117765gH != null) {
            sbA0k.append("  sent: ");
            sbA0k.append(c117765gH);
            sbA0k.append("\n");
        }
        if (!immutableMapCopyOf.isEmpty()) {
            sbA0k.append("  received:\n");
            A00(immutableMapCopyOf, sbA0k);
        }
        if (!immutableMapCopyOf2.isEmpty()) {
            sbA0k.append("  queried:\n");
            A00(immutableMapCopyOf2, sbA0k);
        }
        ImmutableMap immutableMapM424of = ImmutableMap.m424of((Object) "InboxBadgeCountUpdate", (Object) sbA0k.toString());
        C24750yX.A0C(immutableMapM424of);
        return immutableMapM424of;
    }

    @Override // p000X.OXY
    public ImmutableMap Ane() {
        return null;
    }

    @Override // p000X.OXY
    public String getName() {
        return "InboxBadgeCountUpdate";
    }
}

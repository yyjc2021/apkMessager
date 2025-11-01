package p000X;

import android.net.Uri;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.xapp.messaging.polls.model.PollDetails;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.ThM, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59047ThM implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ SeI A01;
    public final /* synthetic */ TAv A02;
    public final /* synthetic */ SK4 A03;
    public final /* synthetic */ List A04;
    public final /* synthetic */ Map A05;
    public final /* synthetic */ boolean A06;

    public C59047ThM(SeI seI, TAv tAv, SK4 sk4, List list, Map map, int i, boolean z) {
        this.A05 = map;
        this.A03 = sk4;
        this.A00 = i;
        this.A01 = seI;
        this.A04 = list;
        this.A02 = tAv;
        this.A06 = z;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxNullable mailboxNullable = (MailboxNullable) obj;
        C24750yX.A0G(mailboxNullable, 0);
        Map map = this.A05;
        SK4 sk4 = this.A03;
        map.put(Long.valueOf(sk4.mResultSet.getLong(this.A00, 0)), mailboxNullable.value);
        if (map.size() == C18N.A04(sk4)) {
            C066307b c066307bA09 = AbstractC066207a.A09(0, C18N.A04(sk4));
            ArrayList<PollDetails> arrayListA1R = AnonymousClass177.A1R(c066307bA09);
            Iterator it = c066307bA09.iterator();
            while (it.hasNext()) {
                int iA00 = ((AbstractC09700Me) it).A00();
                ImmutableList immutableListM410of = ImmutableList.m410of();
                ImmutableList immutableListM410of2 = ImmutableList.m410of();
                ImmutableList immutableListM410of3 = ImmutableList.m410of();
                long j = sk4.mResultSet.getLong(iA00, 1);
                long j2 = sk4.mResultSet.getLong(iA00, 0);
                String string = sk4.mResultSet.getString(iA00, 2);
                C2N6.A07(string, "optionText");
                int integer = sk4.mResultSet.getInteger(iA00, 3);
                Boolean nullableBoolean = sk4.mResultSet.getNullableBoolean(iA00, 5);
                arrayListA1R.add(new PollDetails(immutableListM410of, immutableListM410of2, immutableListM410of3, null, string, null, 0, integer, j2, j, false, nullableBoolean != null ? nullableBoolean.booleanValue() : false));
            }
            for (PollDetails pollDetailsA0c : arrayListA1R) {
                List list = this.A04;
                ECS ecs = (ECS) map.get(Long.valueOf(pollDetailsA0c.A02));
                if (ecs != null) {
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                    int iA04 = C18N.A04(ecs);
                    for (int i = 0; i < iA04; i++) {
                        arrayListA0t.add(String.valueOf(ecs.mResultSet.getNullableLong(i, 8)));
                        String string2 = ecs.mResultSet.getString(i, 3);
                        if (string2 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        arrayListA0t2.add(string2);
                        String string3 = ecs.mResultSet.getString(i, 5);
                        if (string3 != null) {
                            try {
                                Uri uriA04 = C0C4.A04(string3);
                                if (uriA04 != null) {
                                    arrayListA0t3.add(uriA04);
                                }
                            } catch (SecurityException | UnsupportedOperationException unused) {
                            }
                        }
                    }
                    pollDetailsA0c = AbstractC56226RyZ.A0c(pollDetailsA0c, arrayListA0t, arrayListA0t2, arrayListA0t3);
                }
                list.add(pollDetailsA0c);
            }
            TAv tAv = this.A02;
            List list2 = this.A04;
            boolean z = this.A06;
            C24750yX.A0G(list2, 0);
            if (list2.isEmpty()) {
                return;
            }
            TSA tsa = tAv.A00;
            if (tsa.A08 != null) {
                tsa.A0H = z;
                TSA.A02(tsa, list2);
                tsa.A03();
            }
        }
    }
}

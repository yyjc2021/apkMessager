package p000X;

import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxNullable;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GxQ implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C30237EEj A01;
    public final /* synthetic */ ImmutableList A02;
    public final /* synthetic */ boolean A03;
    public final /* synthetic */ boolean A04;
    public final /* synthetic */ boolean A05;
    public final /* synthetic */ boolean A06;

    public GxQ(C30237EEj c30237EEj, ImmutableList immutableList, int i, boolean z, boolean z2, boolean z3, boolean z4) {
        this.A01 = c30237EEj;
        this.A00 = i;
        this.A02 = immutableList;
        this.A04 = z;
        this.A05 = z2;
        this.A06 = z3;
        this.A03 = z4;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0091  */
    @Override // com.facebook.msys.mca.MailboxCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        HPM hpm;
        MailboxNullable mailboxNullable = (MailboxNullable) obj;
        C24750yX.A0G(mailboxNullable, 0);
        C30237EEj c30237EEj = this.A01;
        C30237EEj.A01(c30237EEj).A01(this.A00);
        C30237EEj.A07(c30237EEj);
        if (c30237EEj.A0M == null) {
            C24750yX.A0O("param");
            throw C0RU.createAndThrow();
        }
        ECS ecs = (ECS) mailboxNullable.value;
        if (ecs != null) {
            ImmutableList immutableListA0k = this.A02;
            boolean z = this.A04;
            boolean z2 = this.A05;
            boolean z3 = this.A06;
            boolean z4 = this.A03;
            if (C18N.A04(ecs) > 0) {
                String strA0s = AbstractC22357AkI.A0s(ecs, 0);
                String strA0t = AbstractC22357AkI.A0t(ecs, 0);
                String strA0u = AbstractC22357AkI.A0u(ecs, 0);
                String strA0v = AbstractC22357AkI.A0v(ecs, 0);
                Integer nullableInteger = ecs.mResultSet.getNullableInteger(0, 10);
                if (strA0s == null || strA0t == null) {
                    hpm = c30237EEj.A0L;
                    if (hpm == null) {
                        return;
                    }
                } else {
                    if (strA0u == null) {
                        strA0u = "";
                    }
                    if (strA0v == null) {
                        strA0v = "";
                    }
                    C32731FaG c32731FaG = new C32731FaG();
                    c32731FaG.A04 = strA0s;
                    c32731FaG.A03 = strA0t;
                    c32731FaG.A02 = strA0u;
                    c32731FaG.A01 = strA0v;
                    c32731FaG.A00 = nullableInteger;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C30246EEu c30246EEuA05 = C30246EEu.A05(ClientDataSourceIdentifier.A10, C51b.A0T);
                    c30246EEuA05.A00 = c32731FaG;
                    hpm = c30237EEj.A0L;
                    if (hpm == null) {
                        return;
                    }
                    ImmutableList.Builder builder = ImmutableList.builder();
                    builder.add((Object) EEv.A01(EL0.A0E, c30246EEuA05));
                    immutableListA0k = ECI.A0k(builder, immutableListA0k);
                }
            }
            hpm.C5n(immutableListA0k, z, z2, z3, z4);
        }
    }
}

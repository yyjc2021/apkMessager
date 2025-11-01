package p000X;

import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.model.send.SendError;
import com.facebook.msys.mca.MailboxNullable;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public final class ECX extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f1600$t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECX(int i) {
        super(1);
        this.f1600$t = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x00b4, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x00bd, code lost:
    
        if (r0 != null) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x00b2, code lost:
    
        if (r0 == null) goto L105;
     */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Object objCopyOf;
        boolean z;
        HT4 ht4;
        TreeJNI treeJNIA0L;
        switch (this.f1600$t) {
            case 0:
                throw AnonymousClass001.A0R("setName");
            case 1:
                z = !(obj instanceof C28390DZb);
                return Boolean.valueOf(z);
            case 2:
                C56432fa c56432fa = (C56432fa) obj;
                if (c56432fa != null) {
                    objCopyOf = ImmutableList.copyOf(c56432fa);
                    break;
                }
                return C18N.A0c();
            case 3:
                C2C1 c2c1 = (C2C1) obj;
                if (c2c1 != null) {
                    objCopyOf = c2c1.A02;
                    break;
                }
                return C18N.A0c();
            case 4:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                z = false;
                if (abstractC1519679d != null && (ht4 = (HT4) abstractC1519679d.A03) != null && (treeJNIA0L = ht4.A0L(-994399363, C31273Ejt.class, -902657935)) != null && treeJNIA0L.getBooleanValue(-1867169789)) {
                }
                return Boolean.valueOf(z);
            case 5:
                z = true;
                return Boolean.valueOf(z);
            case 6:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                if (mailboxNullable != null) {
                    Object obj2 = mailboxNullable.value;
                    ECS ecs = (ECS) obj2;
                    if (ecs != null) {
                        if (obj2 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        int iA04 = C18N.A04(ecs);
                        ArrayList arrayListA0u = AnonymousClass001.A0u(iA04);
                        for (int i = 0; i < iA04; i++) {
                            GB0 gb0 = new GB0();
                            gb0.A02 = C5QL.PERMANENT_FAILURE;
                            gb0.A00(Integer.valueOf(ecs.mResultSet.getInteger(i, 0)));
                            gb0.A04 = AbstractC22357AkI.A0n(ecs, i);
                            Long lA0o = ECG.A0o(ecs.mResultSet, i, 4);
                            gb0.A01 = lA0o == null ? -1L : lA0o.longValue();
                            arrayListA0u.add(new SendError(gb0));
                        }
                        return new C1FJ(arrayListA0u);
                    }
                }
                return AbstractC165617oR.A0h(AnonymousClass001.A0T("Query/future returned null"));
            case 7:
                BTP btp = (BTP) obj;
                if (btp != null) {
                    objCopyOf = btp.A01;
                    break;
                }
                return C18N.A0c();
            default:
                return null;
        }
    }
}

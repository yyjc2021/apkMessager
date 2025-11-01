package p000X;

import android.content.Intent;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import java.util.Iterator;

/* renamed from: X.EFr, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30264EFr implements MailboxCallback {
    public final InterfaceC50553OYf A00;
    public final InterfaceC50553OYf A01;
    public final InterfaceC12750aj A02;

    public C30264EFr(InterfaceC50553OYf interfaceC50553OYf, InterfaceC50553OYf interfaceC50553OYf2, InterfaceC12750aj interfaceC12750aj) {
        this.A00 = interfaceC50553OYf;
        this.A01 = interfaceC50553OYf2;
        this.A02 = interfaceC12750aj;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        C49Y c49y;
        Intent intentA08;
        Double d;
        ECS ecsA0n = AbstractC22354AkF.A0n((MailboxNullable) obj);
        if (ecsA0n == null || C18N.A04(ecsA0n) <= 0) {
            return;
        }
        Iterator it = AbstractC22359AkK.A14(ecsA0n).iterator();
        while (it.hasNext()) {
            int iA00 = ((AbstractC09700Me) it).A00();
            long j = ecsA0n.mResultSet.getLong(iA00, 0);
            int integer = ecsA0n.mResultSet.getInteger(iA00, 3);
            if (integer == 1) {
                Double nullableDouble = ecsA0n.mResultSet.getNullableDouble(iA00, 2);
                if (nullableDouble != null) {
                    double dDoubleValue = nullableDouble.doubleValue();
                    InterfaceC50553OYf interfaceC50553OYf = this.A01;
                    Long lValueOf = Long.valueOf(j);
                    EGF egf = (EGF) interfaceC50553OYf.AsH(lValueOf);
                    if (dDoubleValue > ((egf == null || (d = egf.A01) == null) ? -1.0d : d.doubleValue())) {
                        if (dDoubleValue < 1.0d) {
                            interfaceC50553OYf.Cju(lValueOf, new EGF(C30333EIp.A0C, nullableDouble));
                            MediaResource mediaResource = (MediaResource) this.A00.AsH(lValueOf);
                            if (mediaResource != null) {
                                c49y = (C49Y) this.A02.get();
                                intentA08 = AnonymousClass001.A08(AbstractC93724aA.A00(75));
                                intentA08.putExtra("resource", mediaResource);
                                intentA08.putExtra(MDo.__redex_internal_original_name, dDoubleValue);
                                c49y.Cur(intentA08);
                            }
                        } else if (dDoubleValue == 1.0d) {
                            interfaceC50553OYf.Cju(lValueOf, new EGF(C30333EIp.A0A, nullableDouble));
                            MediaResource mediaResource2 = (MediaResource) this.A00.AsH(lValueOf);
                            if (mediaResource2 != null) {
                                c49y = (C49Y) this.A02.get();
                                intentA08 = AnonymousClass001.A08(AbstractC165597oP.A00(484));
                                intentA08.putExtra("resource", mediaResource2);
                                c49y.Cur(intentA08);
                            }
                        }
                    }
                } else {
                    this.A01.Cju(Long.valueOf(j), new EGF(C30333EIp.A08, null));
                }
            } else if (integer == 4 || integer == 5) {
                InterfaceC50553OYf interfaceC50553OYf2 = this.A01;
                Long lValueOf2 = Long.valueOf(j);
                interfaceC50553OYf2.Cju(lValueOf2, new EGF(C30333EIp.A09, null));
                this.A00.BUV(lValueOf2);
            }
        }
    }
}

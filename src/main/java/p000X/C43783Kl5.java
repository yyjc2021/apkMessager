package p000X;

import com.meta.common.monad.railway.Result;
import com.meta.wearable.acdc.sdk.auth.ConstellationAuthentication;
import com.meta.wearable.acdc.sdk.device.common.LinkConnectionJob;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Kl5, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43783Kl5 extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f2593$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43783Kl5(LinkConnectionJob linkConnectionJob, InterfaceC44567Kyn interfaceC44567Kyn, UUID uuid, AtomicBoolean atomicBoolean, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(1);
        this.f2593$t = i;
        this.A04 = linkConnectionJob;
        this.A02 = uuid;
        this.A01 = atomicBoolean;
        this.A00 = interfaceC09350Kg;
        this.A03 = interfaceC44567Kyn;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.f2593$t) {
            case 0:
                BT8 bt8 = (BT8) obj;
                C24750yX.A0G(bt8, 0);
                C39705ItX c39705ItX = C39705ItX.A00;
                LinkConnectionJob linkConnectionJob = (LinkConnectionJob) this.A04;
                String str = linkConnectionJob.A0E;
                StringBuilder sbA0w = AbstractC36438HSt.A0w();
                UUID uuid = (UUID) this.A02;
                sbA0w.append(uuid);
                c39705ItX.mo1e(str, AnonymousClass001.A0Z(bt8, "] Constellation authentication failed: ", sbA0w));
                C41877Jqx c41877Jqx = linkConnectionJob.A08;
                long jCurrentTimeMillis = System.currentTimeMillis();
                IFF iff = linkConnectionJob.A04;
                UUID uuid2 = (UUID) iff.A02;
                int i = iff.A00;
                int i2 = linkConnectionJob.A03;
                Integer numValueOf = Integer.valueOf(bt8.A00);
                String str2 = bt8.A02;
                C18P.A1J(uuid, uuid2);
                C41877Jqx.A01(EnumC40071Izl.AUTH_FAILURE, c41877Jqx, numValueOf, str2, uuid2, uuid, i, i2, jCurrentTimeMillis);
                if (((AtomicBoolean) this.A01).compareAndSet(false, true)) {
                    LinkConnectionJob.A02(bt8, linkConnectionJob, (InterfaceC44567Kyn) this.A03, (InterfaceC09350Kg) this.A00);
                    break;
                }
                break;
            case 1:
                Result result = (Result) obj;
                C24750yX.A0G(result, 0);
                LinkConnectionJob linkConnectionJob2 = (LinkConnectionJob) this.A04;
                UUID uuid3 = (UUID) this.A02;
                C43994Kop.A02(result, uuid3, linkConnectionJob2, 43);
                result.A05(new C43783Kl5(linkConnectionJob2, (InterfaceC44567Kyn) this.A03, uuid3, (AtomicBoolean) this.A01, (InterfaceC09350Kg) this.A00, 0));
                break;
            case 2:
                C52851PuW c52851PuW = (C52851PuW) obj;
                C24750yX.A0G(c52851PuW, 0);
                LinkConnectionJob linkConnectionJob3 = (LinkConnectionJob) this.A04;
                C41877Jqx c41877Jqx2 = linkConnectionJob3.A08;
                UUID uuid4 = (UUID) this.A02;
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                IFF iff2 = linkConnectionJob3.A04;
                UUID uuid5 = (UUID) iff2.A02;
                int i3 = iff2.A00;
                int i4 = linkConnectionJob3.A03;
                C18P.A1J(uuid4, uuid5);
                C41877Jqx.A02(EnumC40071Izl.ENCRYPTION_SUCCESS, c41877Jqx2, uuid5, uuid4, i3, i4, jCurrentTimeMillis2);
                C39705ItX c39705ItX2 = C39705ItX.A00;
                String str3 = linkConnectionJob3.A0E;
                StringBuilder sbA0w2 = AbstractC36438HSt.A0w();
                sbA0w2.append(uuid4);
                AbstractC42362K4q.A03(c39705ItX2, c52851PuW, "] Link is encrypted, awaiting authentication with challenges ", str3, sbA0w2);
                C41877Jqx.A02(EnumC40071Izl.AUTH_START, c41877Jqx2, uuid5, uuid4, i3, i4, System.currentTimeMillis());
                ConstellationAuthentication constellationAuthentication = linkConnectionJob3.A01;
                if (constellationAuthentication != null) {
                    constellationAuthentication.startAuthentication(c52851PuW, new C43783Kl5(linkConnectionJob3, (InterfaceC44567Kyn) this.A03, uuid4, (AtomicBoolean) this.A01, (InterfaceC09350Kg) this.A00, 1));
                    break;
                }
                break;
            default:
                Throwable th = (Throwable) obj;
                C24750yX.A0G(th, 0);
                C39705ItX c39705ItX3 = C39705ItX.A00;
                LinkConnectionJob linkConnectionJob4 = (LinkConnectionJob) this.A04;
                String str4 = linkConnectionJob4.A0E;
                StringBuilder sbA0w3 = AbstractC36438HSt.A0w();
                UUID uuid6 = (UUID) this.A02;
                sbA0w3.append(uuid6);
                AbstractC42362K4q.A07(c39705ItX3, "] Link setup failed", str4, sbA0w3, th);
                BT8 bt82 = new BT8(C0RG.A01, AbstractC10760Rg.A1C("Airshield link setup failed to encrypt: ", th), 1);
                C41877Jqx c41877Jqx3 = linkConnectionJob4.A08;
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                IFF iff3 = linkConnectionJob4.A04;
                UUID uuid7 = (UUID) iff3.A02;
                int i5 = iff3.A00;
                int i6 = linkConnectionJob4.A03;
                String str5 = bt82.A02;
                C18O.A1L(uuid6, 1, uuid7);
                C41877Jqx.A01(EnumC40071Izl.ENCRYPTION_FAILURE, c41877Jqx3, 1, str5, uuid7, uuid6, i5, i6, jCurrentTimeMillis3);
                if (((AtomicBoolean) this.A01).compareAndSet(false, true)) {
                    LinkConnectionJob.A02(bt82, linkConnectionJob4, (InterfaceC44567Kyn) this.A03, (InterfaceC09350Kg) this.A00);
                    break;
                }
                break;
        }
        return C0Es.A00;
    }
}

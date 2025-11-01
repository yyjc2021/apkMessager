package p000X;

import com.encryptedbackups.statemanager.model.DeleteBackupException;
import com.encryptedbackups.statemanager.model.FetchVirtualDevicesMetadataException;
import com.encryptedbackups.statemanager.model.RecoveryCodeGenerationException;
import com.encryptedbackups.statemanager.model.RemoveAllDevicesFromBackupException;
import com.facebook.advancedcryptotransport.model.PeerDevice;
import com.facebook.advancedcryptotransport.model.SecurityAlert;
import com.facebook.location.platform.api.Location;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.DTe */
/* loaded from: classes6.dex */
public final class C28284DTe implements MailboxCallback {

    /* renamed from: $t */
    public final int f1347$t;
    public final Object A00;
    public final Object A01;

    public C28284DTe(C22B c22b, C22I c22i, int i) {
        this.f1347$t = i;
        switch (i) {
            case 0:
            case 1:
            case 2:
            case 6:
                this.A01 = c22b;
                this.A00 = c22i;
                break;
            case 3:
            case 4:
            case 5:
            default:
                this.A00 = c22i;
                this.A01 = c22b;
                break;
        }
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        C22I c22i;
        Object objA00;
        C21n c21n;
        C22I c22i2;
        Object obj2;
        Object c27625Cyq;
        Object obj3;
        Object obj4;
        AbstractC62992t9 abstractC62992t9;
        ImmutableList immutableListBuild;
        Number number;
        Number number2;
        Number number3;
        AbstractC62992t9 abstractC62992t92;
        Object obj5;
        switch (this.f1347$t) {
            case 0:
                if (AnonymousClass001.A1U(obj)) {
                    ((C22B) this.A01).A02.CWP(C21n.A06);
                    c22i = (C22I) this.A00;
                    obj4 = CIT.A02;
                    c22i.A05(objA00);
                    break;
                } else {
                    c22i = (C22I) this.A00;
                    objA00 = C23227AzL.A00(new DeleteBackupException());
                    c22i.A05(objA00);
                }
            case 1:
                int iA01 = AnonymousClass001.A01(obj);
                C21n[] c21nArr = C21n.A00;
                int length = c21nArr.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        c21n = c21nArr[i];
                        if (c21n.status != iA01) {
                            i++;
                        }
                    } else {
                        c21n = C21n.A05;
                    }
                }
                ((C22B) this.A01).A02.CWP(c21n);
                int i2 = C21n.A05.status;
                c22i = (C22I) this.A00;
                obj4 = c21n;
                objA00 = iA01 == i2 ? C23227AzL.A00(new C26026COb()) : new C93844aN(obj4);
                c22i.A05(objA00);
                break;
            case 2:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                if ((mailboxNullable != null ? mailboxNullable.value : null) != null) {
                    List list = (List) mailboxNullable.value;
                    if (list != null) {
                        ArrayList arrayListA03 = C22B.A03(list);
                        if (arrayListA03 != null) {
                            c22i2 = (C22I) this.A00;
                            C26063CQg c26063CQg = new C26063CQg();
                            c26063CQg.A00 = arrayListA03;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c27625Cyq = c26063CQg;
                            c22i2.A05(new C93844aN(c27625Cyq));
                            break;
                        } else {
                            C18960nH.A0E("EncryptedBackupsManagerApi", "EncryptedBackups fetchVirtualDevicesMetadata response typecast fails.");
                            C22I.A01((C22I) this.A00, new FetchVirtualDevicesMetadataException());
                            break;
                        }
                    } else {
                        C18960nH.A0E("EncryptedBackupsManagerApi", "EncryptedBackups fetchVirtualDevicesMetadata fails list cast.");
                        C22I.A01((C22I) this.A00, new FetchVirtualDevicesMetadataException());
                        break;
                    }
                } else {
                    C18960nH.A0E("EncryptedBackupsManagerApi", "EncryptedBackups fetchVirtualDevicesMetadata fails.");
                    C22I.A01((C22I) this.A00, new FetchVirtualDevicesMetadataException());
                    break;
                }
            case 3:
                CS0 cs0 = (CS0) obj;
                C3K0 c3k0 = (C3K0) this.A01;
                c3k0.A02.markerPoint(1021655643, c3k0.A01, "eb_manager_generate_recovery_code_and_virtual_device_id_end");
                if (cs0 == null || (obj2 = cs0.A00) == null) {
                    c3k0.A04("recovery code is null");
                    c22i = (C22I) this.A00;
                    objA00 = C23227AzL.A00(new RecoveryCodeGenerationException());
                    c22i.A05(objA00);
                    break;
                } else {
                    c3k0.A00();
                    c22i = (C22I) this.A00;
                    obj4 = obj2;
                    c22i.A05(objA00);
                }
                break;
            case 4:
                CS0 cs02 = (CS0) obj;
                C3K0 c3k02 = (C3K0) this.A01;
                c3k02.A02.markerPoint(1021655643, c3k02.A01, "eb_manager_generate_recovery_code_and_virtual_device_id_end");
                if (cs02 != null) {
                    String str = cs02.A00;
                    String str2 = cs02.A01;
                    if (str != null && str2 != null) {
                        c3k02.A00();
                        c22i = (C22I) this.A00;
                        C26212CYt c26212CYt = new C26212CYt();
                        c26212CYt.A00 = str;
                        c26212CYt.A01 = str2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        obj4 = c26212CYt;
                        c22i.A05(objA00);
                        break;
                    }
                }
                c3k02.A04("recovery code or virtual device id is null");
                c22i = (C22I) this.A00;
                objA00 = C23227AzL.A00(new RecoveryCodeGenerationException());
                c22i.A05(objA00);
            case 5:
                MailboxNullable mailboxNullable2 = (MailboxNullable) obj;
                if (mailboxNullable2 != null && (obj3 = mailboxNullable2.value) != null && !obj3.equals(false)) {
                    C22B c22b = (C22B) this.A01;
                    c22b.A04.A01(new C22463Am3(c22b, (C22I) this.A00, 3));
                    break;
                } else {
                    c22i2 = (C22I) this.A00;
                    c27625Cyq = new C27625Cyq(false, null);
                    c22i2.A05(new C93844aN(c27625Cyq));
                    break;
                }
                break;
            case 6:
                if (AnonymousClass001.A1U(obj)) {
                    ((C22B) this.A01).A02.CWP(C21n.A03);
                    c22i = (C22I) this.A00;
                    obj4 = CIU.A02;
                    c22i.A05(objA00);
                    break;
                } else {
                    c22i = (C22I) this.A00;
                    objA00 = C23227AzL.A00(new RemoveAllDevicesFromBackupException());
                    c22i.A05(objA00);
                }
            case 7:
                Object obj6 = ((MailboxNullable) obj).value;
                if (obj6 == null) {
                    abstractC62992t9 = (AbstractC62992t9) this.A01;
                    immutableListBuild = null;
                } else {
                    ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                    Iterator itA10 = AbstractC22353AkE.A10(obj6);
                    while (itA10.hasNext()) {
                        HashMap map = (HashMap) itA10.next();
                        String strA01 = C32781af.A01("wa_device_id", map);
                        Object obj7 = map.get("encoded_remote_identity_key");
                        Preconditions.checkNotNull(obj7);
                        String string = obj7.toString();
                        String strA012 = C32781af.A01("platform", map);
                        String strA013 = C32781af.A01(AnonymousClass000.A00(311), map);
                        String strA014 = C32781af.A01("model", map);
                        Number number4 = map.get("first_seen_timestamp_ms") != null ? (Number) map.get("first_seen_timestamp_ms") : null;
                        if (map.get("last_seen_timestamp_seconds") != null) {
                            map.get("last_seen_timestamp_seconds");
                        }
                        if (map.get("registration_timestamp_seconds") != null) {
                            map.get("registration_timestamp_seconds");
                        }
                        Double d = map.get(Location.LATITUDE) != null ? new Double(((Number) map.get(Location.LATITUDE)).doubleValue()) : null;
                        Double d2 = map.get("longitude") != null ? new Double(((Number) map.get("longitude")).doubleValue()) : null;
                        String strA015 = C32781af.A01("location", map);
                        String strA016 = C32781af.A01("ip", map);
                        Object obj8 = map.get("is_current_device");
                        Preconditions.checkNotNull(obj8);
                        Boolean bool = (Boolean) obj8;
                        Integer num = ("Secure storage".equals(strA014) || "65539".equals(strA01)) ? C0RG.A01 : C0RG.A00;
                        HashSet hashSetA0x = AnonymousClass001.A0x();
                        C2N6.A07(string, "instanceId");
                        C2N6.A07(num, "deviceEndpointType");
                        HashSet hashSetA0e = AbstractC93764aE.A0e("deviceEndpointType", hashSetA0x, hashSetA0x);
                        Integer numA00 = C32781af.A00(strA012);
                        C2N6.A07(numA00, "platform");
                        HashSet hashSetA13 = AbstractC22362AkN.A13("platform", hashSetA0e);
                        Long lValueOf = Long.valueOf(number4 == null ? 0L : number4.longValue());
                        C2N6.A07(lValueOf, "firstSeenTimestampMillis");
                        Long lValueOf2 = Long.valueOf((map.get("last_seen_timestamp_seconds") == null || (number3 = (Number) map.get("last_seen_timestamp_seconds")) == null) ? Long.valueOf((map.get("registration_timestamp_seconds") == null || (number = (Number) map.get("registration_timestamp_seconds")) == null) ? 0L : TimeUnit.SECONDS.toMillis(number.longValue())).longValue() : TimeUnit.SECONDS.toMillis(number3.longValue()));
                        C2N6.A07(lValueOf2, "lastSeenTimestampMillis");
                        Long lValueOf3 = Long.valueOf((map.get("registration_timestamp_seconds") == null || (number2 = (Number) map.get("registration_timestamp_seconds")) == null) ? 0L : TimeUnit.SECONDS.toMillis(number2.longValue()));
                        C2N6.A07(lValueOf3, "registrationTimestampMillis");
                        PeerDevice peerDevice = new PeerDevice(d, d2, num, numA00, lValueOf, lValueOf2, lValueOf3, strA01, string, strA016, strA015, strA013, strA014, hashSetA13, bool.booleanValue());
                        if (peerDevice.A00() != C0RG.A01 || ((C32781af) this.A00).A05.A05) {
                            builderA0x.add((Object) peerDevice);
                        }
                    }
                    abstractC62992t9 = (AbstractC62992t9) this.A01;
                    immutableListBuild = builderA0x.build();
                }
                abstractC62992t9.set(immutableListBuild);
                break;
            case 8:
                MailboxNullable mailboxNullable3 = (MailboxNullable) obj;
                ImmutableList immutableListBuild2 = null;
                if (mailboxNullable3 == null || (obj5 = mailboxNullable3.value) == null) {
                    abstractC62992t92 = (AbstractC62992t9) this.A01;
                } else {
                    ECS ecs = (ECS) obj5;
                    int iA04 = C18N.A04(ecs);
                    ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
                    for (int i3 = 0; i3 < iA04; i3++) {
                        String strA0r = AbstractC22357AkI.A0r(ecs, i3);
                        Integer numValueOf = Integer.valueOf(AbstractC22357AkI.A02(ecs, i3));
                        String string2 = numValueOf != null ? numValueOf.toString() : null;
                        C32781af c32781af = C32781af.$redex_init_class;
                        Integer num2 = ("Secure storage".equals(strA0r) || "65539".equals(string2)) ? C0RG.A01 : C0RG.A00;
                        if (num2 != C0RG.A01 || ((C32781af) this.A00).A05.A05) {
                            HashSet hashSetA0x2 = AnonymousClass001.A0x();
                            C2N6.A07(num2, "deviceEndpointType");
                            HashSet hashSetA0e2 = AbstractC93764aE.A0e("deviceEndpointType", hashSetA0x2, hashSetA0x2);
                            Integer numA002 = AbstractC26225CZh.A00(AbstractC22357AkI.A01(ecs, i3));
                            C2N6.A07(numA002, "deviceChangeType");
                            HashSet hashSetA132 = AbstractC22362AkN.A13("deviceChangeType", hashSetA0e2);
                            C2N6.A07(numValueOf, "deviceId");
                            Long lValueOf4 = Long.valueOf(ecs.mResultSet.getLong(i3, 4));
                            C2N6.A07(lValueOf4, "createdTimestampMillis");
                            String strA0t = AbstractC22357AkI.A0t(ecs, i3);
                            Integer numA003 = C32781af.A00(AbstractC22357AkI.A0s(ecs, i3));
                            C2N6.A07(numA003, "platform");
                            HashSet hashSetA133 = AbstractC22362AkN.A13("platform", hashSetA132);
                            SecurityAlert securityAlert = new SecurityAlert();
                            C2N6.A07(lValueOf4, "createdTimestampMillis");
                            securityAlert.A04 = lValueOf4;
                            securityAlert.A00 = numA002;
                            securityAlert.A01 = num2;
                            C2N6.A07(numValueOf, "deviceId");
                            securityAlert.A02 = numValueOf;
                            securityAlert.A05 = strA0t;
                            securityAlert.A06 = strA0r;
                            securityAlert.A03 = numA003;
                            securityAlert.A07 = Collections.unmodifiableSet(hashSetA133);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            builderA0x2.add((Object) securityAlert);
                        }
                    }
                    abstractC62992t92 = (AbstractC62992t9) this.A01;
                    immutableListBuild2 = builderA0x2.build();
                }
                abstractC62992t92.set(immutableListBuild2);
                break;
            default:
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A01, false, 0, 1, "MCAMailboxMarkInboxFolderSeen", "MarkInboxFolderSeen", C22420AlK.A01(this, 57));
                break;
        }
    }

    public C28284DTe(Object obj, Object obj2, int i) {
        this.f1347$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }
}

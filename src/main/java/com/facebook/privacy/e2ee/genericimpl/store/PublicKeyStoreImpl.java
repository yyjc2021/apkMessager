package com.facebook.privacy.e2ee.genericimpl.store;

import com.facebook.privacy.e2ee.PeerPublicKey;
import com.facebook.privacy.e2ee.PeerPublicKeyStore;
import com.facebook.privacy.e2ee.PublicKeyType;
import java.io.IOException;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC12100Xa;
import p000X.AbstractC44814L6t;
import p000X.AbstractC64452vz;
import p000X.AnonymousClass001;
import p000X.C06F;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C38441lR;
import p000X.C47P;
import p000X.C4MK;
import p000X.C4N7;
import p000X.InterfaceC056402f;
import p000X.InterfaceC17960lN;
import p000X.MHF;

/* loaded from: classes9.dex */
public final class PublicKeyStoreImpl implements PeerPublicKeyStore {
    public static final Companion Companion = new Companion();
    public final InterfaceC17960lN clock;
    public final C38441lR jsonFactory;
    public final C47P objectMapper;
    public final InterfaceC056402f sharedPreferences;

    public PublicKeyStoreImpl(InterfaceC056402f interfaceC056402f, InterfaceC17960lN interfaceC17960lN) {
        C18P.A1I(interfaceC056402f, interfaceC17960lN);
        this.clock = interfaceC17960lN;
        this.sharedPreferences = interfaceC056402f;
        this.objectMapper = new C47P();
        this.jsonFactory = new C38441lR();
    }

    private final boolean clearPublicKeys(boolean z) {
        C06F c06fAQD = this.sharedPreferences.AQD();
        c06fAQD.A07(getKeyToUse(z));
        c06fAQD.A08(PublicKeyStoreImplKt.KEYS_UPDATE_TIMESTAMP, (int) TimeUnit.MILLISECONDS.toSeconds(this.clock.now()));
        return c06fAQD.A0D();
    }

    public static /* synthetic */ boolean clearPublicKeys$default(PublicKeyStoreImpl publicKeyStoreImpl, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return publicKeyStoreImpl.clearPublicKeys(z);
    }

    private final String getKeyToUse(boolean z) {
        if (z) {
            return PublicKeyStoreImplKt.VESTA_BACKUP_PUBLIC_KEY_VALUE;
        }
        if (z) {
            throw C18N.A16();
        }
        return PublicKeyStoreImplKt.DEVICE_TO_DEVICE_KEYS_VALUE;
    }

    private final List readFromStore(InterfaceC056402f interfaceC056402f, boolean z) {
        String string = interfaceC056402f.getString(getKeyToUse(z), "");
        C24750yX.A0F(string);
        if (string.length() == 0) {
            return AnonymousClass001.A0t();
        }
        try {
            Object objA0N = this.objectMapper.A0N(new AbstractC64452vz<List<? extends PeerPublicKeyWireModel>>() { // from class: com.facebook.privacy.e2ee.genericimpl.store.PublicKeyStoreImpl$readFromStore$typeRef$1
            }, string);
            C24750yX.A0F(objA0N);
            return (List) objA0N;
        } catch (IOException e) {
            C18960nH.A0H(PublicKeyStoreImplKt.TAG, "readFromStorage: failure", e);
            return AnonymousClass001.A0t();
        }
    }

    public static /* synthetic */ List readFromStore$default(PublicKeyStoreImpl publicKeyStoreImpl, InterfaceC056402f interfaceC056402f, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return publicKeyStoreImpl.readFromStore(interfaceC056402f, z);
    }

    private final boolean writeToStore(InterfaceC056402f interfaceC056402f, List list, boolean z) {
        StringWriter stringWriter = new StringWriter();
        try {
            C4MK c4mkA04 = this.jsonFactory.A04(stringWriter);
            try {
                ((C4N7) c4mkA04).A01 = this.objectMapper;
                c4mkA04.A0X(list);
                c4mkA04.close();
                String strA03 = C24750yX.A03(stringWriter);
                C06F c06fAQD = interfaceC056402f.AQD();
                c06fAQD.A0A(getKeyToUse(z), strA03);
                c06fAQD.A08(PublicKeyStoreImplKt.KEYS_UPDATE_TIMESTAMP, (int) TimeUnit.MILLISECONDS.toSeconds(this.clock.now()));
                return c06fAQD.A0D();
            } finally {
            }
        } catch (IOException e) {
            C18960nH.A0H(PublicKeyStoreImplKt.TAG, "writeToStorage: failure", e);
            return false;
        }
    }

    public static /* synthetic */ boolean writeToStore$default(PublicKeyStoreImpl publicKeyStoreImpl, InterfaceC056402f interfaceC056402f, List list, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return publicKeyStoreImpl.writeToStore(interfaceC056402f, list, z);
    }

    @Override // com.facebook.privacy.e2ee.PeerPublicKeyStore
    public boolean clearVestaBackupPublicKey() {
        return clearPublicKeys(true);
    }

    @Override // com.facebook.privacy.e2ee.PeerPublicKeyStore
    public int getLatestStorageUpdateTimestampSec() {
        return this.sharedPreferences.getInt(PublicKeyStoreImplKt.KEYS_UPDATE_TIMESTAMP, 0);
    }

    @Override // com.facebook.privacy.e2ee.PeerPublicKeyStore
    public PeerPublicKey getPublicKeyForDevice(String str) {
        C24750yX.A0G(str, 0);
        for (PeerPublicKeyWireModel peerPublicKeyWireModel : readFromStore(this.sharedPreferences, false)) {
            String str2 = peerPublicKeyWireModel.deviceUuid;
            if (C24750yX.areEqual(str2, str)) {
                return new PeerPublicKey(str2, peerPublicKeyWireModel.getPublicKey(), MHF.valueOf(peerPublicKeyWireModel.getVersion()), PublicKeyType.valueOf(peerPublicKeyWireModel.getKeyType()), peerPublicKeyWireModel.creationTimeOnDevice);
            }
        }
        return null;
    }

    @Override // com.facebook.privacy.e2ee.PeerPublicKeyStore
    public List getPublicKeys() {
        return Companion.fromSerializableKeyList(readFromStore(this.sharedPreferences, false));
    }

    @Override // com.facebook.privacy.e2ee.PeerPublicKeyStore
    public PeerPublicKey getVestaBackupPublicKey() {
        return (PeerPublicKey) AbstractC12100Xa.A0Z(Companion.fromSerializableKeyList(readFromStore(this.sharedPreferences, true)));
    }

    @Override // com.facebook.privacy.e2ee.PeerPublicKeyStore
    public synchronized boolean removePublicKey(String str) {
        ArrayList arrayListA0t;
        C24750yX.A0G(str, 0);
        List<PeerPublicKeyWireModel> fromStore = readFromStore(this.sharedPreferences, false);
        arrayListA0t = AnonymousClass001.A0t();
        for (PeerPublicKeyWireModel peerPublicKeyWireModel : fromStore) {
            if (!C24750yX.areEqual(peerPublicKeyWireModel.deviceUuid, str)) {
                arrayListA0t.add(peerPublicKeyWireModel);
            }
        }
        return writeToStore(this.sharedPreferences, arrayListA0t, false);
    }

    @Override // com.facebook.privacy.e2ee.PeerPublicKeyStore
    public boolean storePublicKeys(List list) {
        C24750yX.A0G(list, 0);
        return writeToStore(this.sharedPreferences, Companion.toSerializableKeyList(list), false);
    }

    @Override // com.facebook.privacy.e2ee.PeerPublicKeyStore
    public boolean storeVestaBackupPublicKey(PeerPublicKey peerPublicKey) {
        C24750yX.A0G(peerPublicKey, 0);
        return writeToStore(this.sharedPreferences, Companion.toSerializableKeyList(C24750yX.A07(peerPublicKey)), true);
    }

    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final List fromSerializableKeyList(List list) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                PeerPublicKeyWireModel peerPublicKeyWireModel = (PeerPublicKeyWireModel) it.next();
                arrayListA0t.add(new PeerPublicKey(peerPublicKeyWireModel.deviceUuid, peerPublicKeyWireModel.getPublicKey(), MHF.valueOf(peerPublicKeyWireModel.getVersion()), PublicKeyType.valueOf(peerPublicKeyWireModel.getKeyType()), peerPublicKeyWireModel.creationTimeOnDevice));
            }
            return arrayListA0t;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final List toSerializableKeyList(List list) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                PeerPublicKey peerPublicKey = (PeerPublicKey) it.next();
                PeerPublicKeyWireModel peerPublicKeyWireModel = new PeerPublicKeyWireModel();
                peerPublicKeyWireModel.deviceUuid = peerPublicKey.deviceUuid;
                peerPublicKeyWireModel.setPublicKey(AbstractC44814L6t.A1a(peerPublicKey._publicKey));
                peerPublicKeyWireModel.setVersion(peerPublicKey.version.name());
                peerPublicKeyWireModel.setKeyType(peerPublicKey.keyType.name());
                peerPublicKeyWireModel.creationTimeOnDevice = peerPublicKey.creationTimeOnDevice;
                arrayListA0t.add(peerPublicKeyWireModel);
            }
            return arrayListA0t;
        }

        public Companion() {
        }
    }

    @Override // com.facebook.privacy.e2ee.PeerPublicKeyStore
    public boolean clearPublicKeys() {
        return clearPublicKeys(false);
    }
}

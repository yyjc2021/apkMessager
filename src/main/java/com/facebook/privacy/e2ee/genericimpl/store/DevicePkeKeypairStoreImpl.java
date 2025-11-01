package com.facebook.privacy.e2ee.genericimpl.store;

import android.content.SharedPreferences;
import android.util.Base64;
import com.facebook.privacy.e2ee.DevicePKEKeypair;
import com.facebook.privacy.e2ee.DevicePKEKeypairStore;
import com.facebook.privacy.e2ee.KeyPairVersion;
import com.facebook.privacy.e2ee.PublicKeyType;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AbstractC12100Xa;
import p000X.AbstractC22356AkH;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44814L6t;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.C05A;
import p000X.C06B;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.InterfaceC17960lN;
import p000X.MHF;

/* loaded from: classes9.dex */
public final class DevicePkeKeypairStoreImpl implements DevicePKEKeypairStore {
    public final InterfaceC17960lN clock;
    public final SharedPreferences sharedPreferences;

    public DevicePkeKeypairStoreImpl(SharedPreferences sharedPreferences, InterfaceC17960lN interfaceC17960lN) {
        C18P.A1I(sharedPreferences, interfaceC17960lN);
        this.sharedPreferences = sharedPreferences;
        this.clock = interfaceC17960lN;
    }

    public static /* synthetic */ boolean writeKeypairsToStorage$default(DevicePkeKeypairStoreImpl devicePkeKeypairStoreImpl, Map map, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return devicePkeKeypairStoreImpl.writeKeypairsToStorage(map, z);
    }

    @Override // com.facebook.privacy.e2ee.DevicePKEKeypairStore
    public List getAllKeypairs() {
        return AnonymousClass001.A0v(readKeypairsFromStorage().values());
    }

    @Override // com.facebook.privacy.e2ee.DevicePKEKeypairStore
    public DevicePKEKeypair getKeypair(String str) {
        return (DevicePKEKeypair) readKeypairsFromStorage().get(str);
    }

    @Override // com.facebook.privacy.e2ee.DevicePKEKeypairStore
    public int getSize() {
        return readKeypairsFromStorage().keySet().size();
    }

    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0094: INVOKE (r7 I:com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImpl) VIRTUAL call: com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImpl.tryClearAllKeypairs():boolean A[MD:():boolean (m)], block:B:21:0x0091 */
    public final Map readKeypairsFromStorage() throws JSONException {
        String str;
        DevicePkeKeypairStoreImpl devicePkeKeypairStoreImplTryClearAllKeypairs;
        try {
            String string = this.sharedPreferences.getString(DevicePkeKeypairStoreImplKt.KEYPAIR_MAP_STORE_ROOT, "");
            if (string == null || string.length() == 0) {
                return AnonymousClass001.A0w();
            }
            JSONObject jSONObjectA18 = C18N.A18(string);
            HashMap mapA0w = AnonymousClass001.A0w();
            Iterator<String> itKeys = jSONObjectA18.keys();
            C24750yX.A0C(itKeys);
            while (itKeys.hasNext()) {
                String strA0h = AnonymousClass001.A0h(itKeys);
                JSONObject jSONObject = jSONObjectA18.getJSONObject(strA0h);
                String strOptString = jSONObject.optString(DevicePkeKeypairStoreImplKt.DEVICE_KEY_PAIR_VERSION_JSON_KEY, "");
                mapA0w.put(strA0h, new DevicePKEKeypair(MHF.valueOf(AbstractC44810L6p.A0r(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, jSONObject)), PublicKeyType.valueOf(AbstractC44810L6p.A0r(DevicePkeKeypairStoreImplKt.KEY_TYPE_JSON_KEY, jSONObject)), AbstractC44810L6p.A1b(jSONObject.getString(DevicePkeKeypairStoreImplKt.PRIVATE_KEY_JSON_KEY), 0), AbstractC44810L6p.A1b(jSONObject.getString(DevicePkeKeypairStoreImplKt.PUBLIC_KEY_JSON_KEY), 0), jSONObject.getInt(DevicePkeKeypairStoreImplKt.CREATION_TIME_ON_DEVICE_JSON_KEY), AbstractC44810L6p.A01(strOptString) > 0 ? new KeyPairVersion(Long.parseLong(strOptString)) : null));
            }
            return mapA0w;
        } catch (SecurityException e) {
            e = e;
            str = "Failed to read keypairs from storage";
            C18960nH.A0J(DevicePkeKeypairStoreImplKt.TAG, str, e);
            devicePkeKeypairStoreImplTryClearAllKeypairs.tryClearAllKeypairs();
            return AnonymousClass001.A0w();
        } catch (JSONException e2) {
            e = e2;
            str = "Failed to deserialize keypairs from storage";
            C18960nH.A0J(DevicePkeKeypairStoreImplKt.TAG, str, e);
            devicePkeKeypairStoreImplTryClearAllKeypairs.tryClearAllKeypairs();
            return AnonymousClass001.A0w();
        }
    }

    @Override // com.facebook.privacy.e2ee.DevicePKEKeypairStore
    public boolean shouldRegisterKey(long j) {
        long j2 = this.sharedPreferences.getLong(DevicePkeKeypairStoreImplKt.LAST_UPLOAD_TIMESTAMP_KEY, 0L);
        return j2 == 0 || this.clock.now() - j2 > TimeUnit.DAYS.toMillis(j);
    }

    @Override // com.facebook.privacy.e2ee.DevicePKEKeypairStore
    public synchronized boolean tryAddKeypair(DevicePKEKeypair devicePKEKeypair, int i) {
        boolean zWriteKeypairsToStorage;
        C24750yX.A0G(devicePKEKeypair, 0);
        Map keypairsFromStorage = readKeypairsFromStorage();
        keypairsFromStorage.put(devicePKEKeypair.pkFingerPrint, devicePKEKeypair);
        if (i <= 0 || keypairsFromStorage.keySet().size() <= i) {
            zWriteKeypairsToStorage = writeKeypairsToStorage(keypairsFromStorage, true);
        } else {
            List<DevicePKEKeypair> listSubList = AbstractC12100Xa.A0s(AbstractC12100Xa.A0m(keypairsFromStorage.values()), new Comparator() { // from class: com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImpl$tryAddKeypair$$inlined$sortedByDescending$1
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return C06B.A00(Integer.valueOf(((DevicePKEKeypair) obj2).creationTimeOnDevice), Integer.valueOf(((DevicePKEKeypair) obj).creationTimeOnDevice));
                }
            }).subList(0, i);
            ArrayList arrayListA1R = AnonymousClass177.A1R(listSubList);
            for (DevicePKEKeypair devicePKEKeypair2 : listSubList) {
                AbstractC22356AkH.A1V(devicePKEKeypair2.pkFingerPrint, devicePKEKeypair2, arrayListA1R);
            }
            zWriteKeypairsToStorage = writeKeypairsToStorage(C05A.A08(arrayListA1R), true);
        }
        return zWriteKeypairsToStorage;
    }

    @Override // com.facebook.privacy.e2ee.DevicePKEKeypairStore
    public boolean tryClearAllKeypairs() {
        return this.sharedPreferences.edit().remove(DevicePkeKeypairStoreImplKt.KEYPAIR_MAP_STORE_ROOT).remove(DevicePkeKeypairStoreImplKt.LAST_UPLOAD_TIMESTAMP_KEY).commit();
    }

    @Override // com.facebook.privacy.e2ee.DevicePKEKeypairStore
    public boolean tryClearKeypair(String str) throws JSONException {
        C24750yX.A0G(str, 0);
        Map keypairsFromStorage = readKeypairsFromStorage();
        keypairsFromStorage.remove(str);
        return writeKeypairsToStorage(keypairsFromStorage, false);
    }

    @Override // com.facebook.privacy.e2ee.DevicePKEKeypairStore
    public boolean tryClearKeypairsOlderThan(long j) throws JSONException {
        Map keypairsFromStorage = readKeypairsFromStorage();
        long seconds = TimeUnit.MILLISECONDS.toSeconds(this.clock.now()) - j;
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        Iterator itA12 = AnonymousClass001.A12(keypairsFromStorage);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            if (((DevicePKEKeypair) entryA13.getValue()).creationTimeOnDevice > seconds) {
                AbstractC93754aD.A1P(linkedHashMapA10, entryA13);
            }
        }
        return writeKeypairsToStorage(linkedHashMapA10, false);
    }

    public final boolean writeKeypairsToStorage(Map map, boolean z) throws JSONException {
        C24750yX.A0G(map, 0);
        try {
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                String strA0j = AnonymousClass001.A0j(entryA13);
                DevicePKEKeypair devicePKEKeypair = (DevicePKEKeypair) entryA13.getValue();
                JSONObject jSONObjectA152 = AnonymousClass001.A15();
                AbstractC44814L6t.A1R(devicePKEKeypair.version, DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, jSONObjectA152);
                AbstractC44814L6t.A1R(devicePKEKeypair.keyType, DevicePkeKeypairStoreImplKt.KEY_TYPE_JSON_KEY, jSONObjectA152);
                jSONObjectA152.put(DevicePkeKeypairStoreImplKt.PRIVATE_KEY_JSON_KEY, Base64.encodeToString(AbstractC44814L6t.A1a(devicePKEKeypair._privateKey), 0));
                jSONObjectA152.put(DevicePkeKeypairStoreImplKt.PUBLIC_KEY_JSON_KEY, Base64.encodeToString(AbstractC44814L6t.A1a(devicePKEKeypair._publicKey), 0));
                jSONObjectA152.put(DevicePkeKeypairStoreImplKt.CREATION_TIME_ON_DEVICE_JSON_KEY, devicePKEKeypair.creationTimeOnDevice);
                KeyPairVersion keyPairVersion = devicePKEKeypair.keyPairVersion;
                if (keyPairVersion != null) {
                    jSONObjectA152.put(DevicePkeKeypairStoreImplKt.DEVICE_KEY_PAIR_VERSION_JSON_KEY, String.valueOf(keyPairVersion.versionNumber));
                }
                jSONObjectA15.put(strA0j, jSONObjectA152);
            }
            SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
            editorEdit.putString(DevicePkeKeypairStoreImplKt.KEYPAIR_MAP_STORE_ROOT, jSONObjectA15.toString());
            if (z) {
                editorEdit.putLong(DevicePkeKeypairStoreImplKt.LAST_UPLOAD_TIMESTAMP_KEY, this.clock.now());
            }
            return editorEdit.commit();
        } catch (JSONException e) {
            C18960nH.A0J(DevicePkeKeypairStoreImplKt.TAG, "Failed to write keypairs to storage", e);
            tryClearAllKeypairs();
            return false;
        }
    }
}

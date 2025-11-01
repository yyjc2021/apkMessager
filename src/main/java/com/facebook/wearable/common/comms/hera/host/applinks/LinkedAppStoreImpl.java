package com.facebook.wearable.common.comms.hera.host.applinks;

import com.facebook.wearable.airshield.security.PrivateKey;
import java.nio.ByteBuffer;
import java.util.UUID;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44811L6q;
import p000X.AbstractC44815L6u;
import p000X.AnonymousClass001;
import p000X.C06F;
import p000X.C24750yX;
import p000X.C40462JFf;
import p000X.InterfaceC056402f;
import p000X.InterfaceC55838Rql;

/* loaded from: classes9.dex */
public final class LinkedAppStoreImpl implements InterfaceC55838Rql {
    public static final String BTC_ADDRESS_PREFIX = "btc_address_";
    public static final Companion Companion = new Companion();
    public static final String KEY_APP_PRIVATE_KEY = "app-private-key";
    public static final String KEY_APP_SERVICE_UUID = "app-service-uuid";
    public final InterfaceC056402f prefs;

    public LinkedAppStoreImpl(InterfaceC056402f interfaceC056402f) {
        C24750yX.A0G(interfaceC056402f, 1);
        this.prefs = interfaceC056402f;
    }

    @Override // p000X.InterfaceC55838Rql
    public PrivateKey getAppPrivateKey() {
        String string = this.prefs.getString(KEY_APP_PRIVATE_KEY, null);
        if (string == null) {
            return null;
        }
        C40462JFf c40462JFf = PrivateKey.Companion;
        byte[] bArrA1b = AbstractC44810L6p.A1b(string, 2);
        PrivateKey privateKey = new PrivateKey();
        privateKey.setRaw(bArrA1b);
        return privateKey;
    }

    public UUID getAppServiceUUID() {
        String string = this.prefs.getString(KEY_APP_SERVICE_UUID, null);
        if (string != null) {
            return Companion.toUUID(AbstractC44810L6p.A1b(string, 2));
        }
        return null;
    }

    public String getBtcAddress(UUID uuid) {
        C24750yX.A0G(uuid, 0);
        return this.prefs.getString(AnonymousClass001.A0Z(uuid, BTC_ADDRESS_PREFIX, AnonymousClass001.A0k()), null);
    }

    @Override // p000X.InterfaceC55838Rql
    public void saveAppPrivateKey(PrivateKey privateKey) {
        C24750yX.A0G(privateKey, 0);
        C06F c06fAQD = this.prefs.AQD();
        c06fAQD.A0A(KEY_APP_PRIVATE_KEY, AbstractC44811L6q.A0l(privateKey.serialize()));
        c06fAQD.A05();
    }

    public void saveAppServiceUUID(UUID uuid) {
        C24750yX.A0G(uuid, 0);
        C06F c06fAQD = this.prefs.AQD();
        c06fAQD.A0A(KEY_APP_SERVICE_UUID, AbstractC44811L6q.A0l(AbstractC44815L6u.A1Y(uuid)));
        c06fAQD.A05();
    }

    public void saveBtcAddress(UUID uuid, String str) {
        C24750yX.A0I(uuid, str);
        C06F c06fAQD = this.prefs.AQD();
        c06fAQD.A0A(AnonymousClass001.A0Z(uuid, BTC_ADDRESS_PREFIX, AnonymousClass001.A0k()), str);
        c06fAQD.A05();
    }

    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public static /* synthetic */ void getBTC_ADDRESS_PREFIX$annotations() {
        }

        public static /* synthetic */ void getKEY_APP_PRIVATE_KEY$annotations() {
        }

        public static /* synthetic */ void getKEY_APP_SERVICE_UUID$annotations() {
        }

        public final byte[] toByteArray(UUID uuid) {
            C24750yX.A0G(uuid, 0);
            return AbstractC44815L6u.A1Y(uuid);
        }

        public final UUID toUUID(byte[] bArr) {
            C24750yX.A0G(bArr, 0);
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            return new UUID(byteBufferWrap.getLong(), byteBufferWrap.getLong());
        }

        public Companion() {
        }
    }
}

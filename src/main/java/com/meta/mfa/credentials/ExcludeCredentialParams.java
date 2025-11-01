package com.meta.mfa.credentials;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p000X.AbstractC33497Fqa;
import p000X.C0RU;
import p000X.C18P;
import p000X.C2WP;
import p000X.C47R;
import p000X.C55073RZm;
import p000X.C5IV;
import p000X.MNK;
import p000X.OJ2;
import p000X.OZ0;

@Serializable
/* loaded from: classes9.dex */
public final class ExcludeCredentialParams {

    /* renamed from: id */
    public final byte[] f3854id;
    public final List transports;
    public final String type;
    public static final Companion Companion = new Companion();
    public static final C47R[] $childSerializers = {null, null, new C2WP(C5IV.A01)};

    public final class Companion {
        public final C47R serializer() {
            return OJ2.A00;
        }
    }

    public ExcludeCredentialParams(byte[] bArr, String str, List list) {
        C18P.A1I(bArr, str);
        this.f3854id = bArr;
        this.type = str;
        this.transports = list;
    }

    public static /* synthetic */ void getId$annotations() {
    }

    public static /* synthetic */ void getTransports$annotations() {
    }

    public static /* synthetic */ void getType$annotations() {
    }

    public static final /* synthetic */ void write$Self$fbandroid_java_com_meta_mfa_credentials_credentials(ExcludeCredentialParams excludeCredentialParams, OZ0 oz0, SerialDescriptor serialDescriptor) {
        C47R[] c47rArr = $childSerializers;
        oz0.AR6(excludeCredentialParams.f3854id, C55073RZm.A00, serialDescriptor, 0);
        oz0.ARA(excludeCredentialParams.type, serialDescriptor, 1);
        if (oz0.D7h() || excludeCredentialParams.transports != null) {
            oz0.AR5(excludeCredentialParams.transports, c47rArr[2], serialDescriptor, 2);
        }
    }

    public final byte[] getId() {
        return this.f3854id;
    }

    public final List getTransports() {
        return this.transports;
    }

    public final String getType() {
        return this.type;
    }

    public /* synthetic */ ExcludeCredentialParams(int i, byte[] bArr, String str, List list, MNK mnk) {
        if (3 != (i & 3)) {
            AbstractC33497Fqa.A00(OJ2.A01, i, 3);
            throw C0RU.createAndThrow();
        }
        this.f3854id = bArr;
        this.type = str;
        if ((i & 4) == 0) {
            this.transports = null;
        } else {
            this.transports = list;
        }
    }

    public /* synthetic */ ExcludeCredentialParams(byte[] bArr, String str, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(bArr, str, (i & 4) != 0 ? null : list);
    }
}

package com.facebook.msys.cql.dataclasses;

import com.facebook.messaging.dataclasses.threadmetadata.ThreadMetadata;
import com.facebook.messaging.dataclasses.threadmetadata.ThreadMetadataSerializer;
import p000X.AnonymousClass001;
import p000X.C02M;
import p000X.C4LI;
import p000X.C50812Lu;

/* loaded from: classes2.dex */
public final class ThreadMetadataAdapter extends C4LI {
    public static final C50812Lu Companion = new C50812Lu();
    public static final ThreadMetadataAdapter INSTANCE = new ThreadMetadataAdapter();

    @Override // p000X.C4LI
    public ThreadMetadata toAdaptedObject(String str) {
        if (str == null) {
            throw AnonymousClass001.A0R("Trying to create ThreadMetadata from null string");
        }
        C02M.A05("ThreadMetadataAdapter.toAdaptedObject.Deserialize", 896616569);
        try {
            ThreadMetadata threadMetadataFromString = ThreadMetadataSerializer.fromString(str);
            if (threadMetadataFromString == null) {
                throw AnonymousClass001.A0R("ThreadMetadata deserialization failed");
            }
            C02M.A00(2073494177);
            return threadMetadataFromString;
        } catch (Throwable th) {
            C02M.A00(1388633988);
            throw th;
        }
    }

    @Override // p000X.C4LI
    public ThreadMetadata toNullableAdaptedObject(String str) {
        if (str == null) {
            return null;
        }
        C02M.A05("ThreadMetadataAdapter.toNullableAdaptedObject.Deserialize", -1651333892);
        try {
            ThreadMetadata threadMetadataFromString = ThreadMetadataSerializer.fromString(str);
            C02M.A00(131500484);
            return threadMetadataFromString;
        } catch (Throwable th) {
            C02M.A00(837029235);
            throw th;
        }
    }

    public /* bridge */ /* synthetic */ Object toNullableRawObject(Object obj) {
        ThreadMetadata threadMetadata = (ThreadMetadata) obj;
        if (threadMetadata != null) {
            return ThreadMetadataSerializer.toString(threadMetadata);
        }
        return null;
    }

    public String toRawObject(ThreadMetadata threadMetadata) {
        String string;
        if (threadMetadata == null || (string = ThreadMetadataSerializer.toString(threadMetadata)) == null) {
            throw AnonymousClass001.A0R("Trying to get string from null ThreadMetadata");
        }
        return string;
    }

    public String toNullableRawObject(ThreadMetadata threadMetadata) {
        if (threadMetadata != null) {
            return ThreadMetadataSerializer.toString(threadMetadata);
        }
        return null;
    }
}

package org.chromium.net;

import android.os.ParcelFileDescriptor;
import java.io.File;
import java.nio.ByteBuffer;
import p000X.AnonymousClass001;
import p000X.C55134Rap;
import p000X.C55135Raq;
import p000X.C55497Riy;
import p000X.C55498Riz;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class UploadDataProviders {
    public static UploadDataProvider create(ParcelFileDescriptor parcelFileDescriptor) {
        C55135Raq c55135Raq = new C55135Raq(parcelFileDescriptor);
        C55498Riz c55498Riz = new C55498Riz();
        c55498Riz.A00 = AnonymousClass001.A0S();
        c55498Riz.A01 = c55135Raq;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c55498Riz;
    }

    public static UploadDataProvider create(byte[] bArr, int i, int i2) {
        ByteBuffer byteBufferSlice = ByteBuffer.wrap(bArr, i, i2).slice();
        C55497Riy c55497Riy = new C55497Riy();
        c55497Riy.A00 = byteBufferSlice;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c55497Riy;
    }

    public static UploadDataProvider create(File file) {
        C55134Rap c55134Rap = new C55134Rap(file);
        C55498Riz c55498Riz = new C55498Riz();
        c55498Riz.A00 = AnonymousClass001.A0S();
        c55498Riz.A01 = c55134Rap;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c55498Riz;
    }

    public static UploadDataProvider create(byte[] bArr) {
        return create(bArr, 0, bArr.length);
    }

    public static UploadDataProvider create(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferSlice = byteBuffer.slice();
        C55497Riy c55497Riy = new C55497Riy();
        c55497Riy.A00 = byteBufferSlice;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c55497Riy;
    }
}

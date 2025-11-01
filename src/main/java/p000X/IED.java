package p000X;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.provider.ContactsContract;
import android.provider.MediaStore;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes8.dex */
public final class IED extends AbstractC64512w6 {
    public ContentResolver A00;

    @Override // p000X.AbstractC64512w6
    public C2CF A00(C2CD c2cd) throws IOException {
        InputStream inputStreamOpenInputStream;
        C24750yX.A0G(c2cd, 0);
        Uri uri = c2cd.A05;
        C24750yX.A0C(uri);
        Uri uri2 = C0CP.A00;
        boolean z = false;
        if (uri.getPath() != null && C0CP.A02(uri) && C18M.A00(79).equals(uri.getAuthority()) && !uri.getPath().startsWith(C0CP.A00.getPath())) {
            z = true;
        }
        if (z) {
            if (C24750yX.A03(uri).endsWith("/photo")) {
                inputStreamOpenInputStream = this.A00.openInputStream(uri);
            } else if (C24750yX.A03(uri).endsWith("/display_photo")) {
                try {
                    AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = this.A00.openAssetFileDescriptor(uri, "r");
                    if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    inputStreamOpenInputStream = assetFileDescriptorOpenAssetFileDescriptor.createInputStream();
                } catch (IOException unused) {
                    throw AnonymousClass001.A0H(AnonymousClass001.A0Z(uri, "Contact photo does not exist: ", AnonymousClass001.A0k()));
                }
            } else {
                inputStreamOpenInputStream = ContactsContract.Contacts.openContactPhotoInputStream(this.A00, uri);
                if (inputStreamOpenInputStream == null) {
                    throw AnonymousClass001.A0H(AnonymousClass001.A0Z(uri, "Contact photo does not exist: ", AnonymousClass001.A0k()));
                }
            }
            if (inputStreamOpenInputStream == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
        } else {
            String string = uri.toString();
            if (string.startsWith(MediaStore.Images.Media.EXTERNAL_CONTENT_URI.toString()) || string.startsWith(MediaStore.Images.Media.INTERNAL_CONTENT_URI.toString())) {
                try {
                    ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = this.A00.openFileDescriptor(uri, "r");
                    if (parcelFileDescriptorOpenFileDescriptor == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    C2CF c2cfA01 = A01(new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()), (int) parcelFileDescriptorOpenFileDescriptor.getStatSize());
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return c2cfA01;
                } catch (FileNotFoundException unused2) {
                }
            }
            inputStreamOpenInputStream = this.A00.openInputStream(uri);
            if (inputStreamOpenInputStream == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
        }
        return A01(inputStreamOpenInputStream, -1);
    }

    @Override // p000X.AbstractC64512w6
    public String A02() {
        return AbstractC93724aA.A00(759);
    }
}

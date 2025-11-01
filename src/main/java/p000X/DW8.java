package p000X;

import android.net.Uri;
import com.facebook.messaging.sharedalbum.model.MediaResourceList;
import com.facebook.messaging.sharedalbum.repository.RepositoryHelperKt;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import java.io.File;
import java.io.IOException;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public final class DW8 implements InterfaceC55815RqB {
    public final /* synthetic */ C183888l0 A00;
    public final /* synthetic */ MediaResource A01;
    public final /* synthetic */ File A02;
    public final /* synthetic */ Function1 A03;

    public DW8(C183888l0 c183888l0, MediaResource mediaResource, File file, Function1 function1) {
        this.A01 = mediaResource;
        this.A02 = file;
        this.A00 = c183888l0;
        this.A03 = function1;
    }

    @Override // p000X.InterfaceC55815RqB
    public void CRK(Uri uri) {
        C18960nH.A0E("SharedAlbumRepositoryHelper", AnonymousClass001.A0Z(uri, "Failed to retrieve backing file for tam uri: ", AnonymousClass001.A0k()));
    }

    @Override // p000X.InterfaceC55815RqB
    public void CRL(Uri uri) {
        MediaResource mediaResource = this.A01;
        File file = this.A02;
        C183888l0 c183888l0 = this.A00;
        Function1 function1 = this.A03;
        try {
            if (C0C4.A04(file.getPath()) != null) {
                if (file.exists()) {
                    uri = Uri.fromFile(file);
                }
                C5VS c5vsA00 = C5VS.A00();
                c5vsA00.A08(mediaResource);
                C24750yX.A0F(uri);
                c5vsA00.A03(uri);
                MediaResource mediaResourceA0p = AbstractC93734aB.A0p(c5vsA00);
                try {
                    byte[] bArrA04 = c183888l0.A04(uri);
                    if (bArrA04 != null) {
                        function1.invoke(RepositoryHelperKt.A04(new MediaResourceList(C24750yX.A07(mediaResourceA0p)), c183888l0, bArrA04));
                    }
                } catch (IOException e) {
                    C18960nH.A0J("SharedAlbumRepositoryHelper", "Failed to get bytes from uri", e);
                }
            }
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
    }
}

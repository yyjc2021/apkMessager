package p000X;

import android.content.ContentResolver;
import android.content.Context;
import com.facebook.inject.FbInjector;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NF1 {
    public Context A00;
    public final ContentResolver A01;
    public final C0M4 A02;

    public NF1() {
        Context contextA00 = FbInjector.A00();
        this.A00 = contextA00;
        this.A01 = (ContentResolver) C28231Dh.A01(contextA00, 131205);
        this.A02 = AbstractC93744aC.A0H();
    }

    public static final NF1 A00() {
        return new NF1();
    }

    public C46045LoY A01(MediaResource mediaResource) {
        String lastPathSegment;
        ContentResolver contentResolver = this.A01;
        InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) this.A02.get();
        String type = mediaResource.A0y;
        if (type == null && (type = contentResolver.getType(mediaResource.A0G)) == null) {
            switch (mediaResource.A0R.ordinal()) {
                case 0:
                case 8:
                case 11:
                    type = "image/jpeg";
                    break;
                case 1:
                case 9:
                case 10:
                case 12:
                case 13:
                    type = "video/mp4";
                    break;
                case 2:
                    type = "audio/MPEG";
                    break;
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                default:
                    throw AnonymousClass001.A0L("Unexpected attachment type");
            }
        }
        C46045LoY c46045LoY = new C46045LoY(type);
        c46045LoY.A00 = contentResolver;
        c46045LoY.A01 = mediaResource;
        switch (mediaResource.A0R.ordinal()) {
            case 0:
            case 1:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
                lastPathSegment = mediaResource.A0G.getLastPathSegment();
                break;
            case 2:
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append(interfaceC17960lN.now());
                sbA0k.append("-");
                sbA0k.append(mediaResource.A08);
                String string = sbA0k.toString();
                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                sbA0k2.append("audioclip-");
                sbA0k2.append((Object) string);
                lastPathSegment = AnonymousClass001.A0e(".mp4", sbA0k2);
                break;
            case 3:
            default:
                throw AnonymousClass001.A0L("Unexpected attachment type");
        }
        c46045LoY.A02 = lastPathSegment;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c46045LoY;
    }
}

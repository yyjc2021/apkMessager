package p000X;

import android.content.ContentResolver;
import android.content.Intent;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.share.model.MessengerPlatformExtensibleShareContentFields;
import com.facebook.p116ui.media.attachments.source.MediaResourceSendSource;
import com.facebook.platform.common.action.PlatformAppCall;
import com.facebook.share.model.ComposerAppAttribution;
import com.facebook.share.model.LinksPreview;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class F2u extends AbstractC46385LzD {
    public static final MediaResourceSendSource A04 = new MediaResourceSendSource(C5VY.A0n, C5VZ.A07);
    public static final String A05 = F2u.class.getName();
    public ContentResolver A00;
    public N0A A01;
    public C27687Czw A02;
    public FAW A03;

    /* JADX WARN: Removed duplicated region for block: B:18:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005c  */
    @Override // p000X.AbstractC46385LzD
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Intent A00(Intent intent, FbUserSession fbUserSession) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        String str;
        String str2;
        String str3;
        int i;
        int i2;
        MessengerPlatformExtensibleShareContentFields messengerPlatformExtensibleShareContentFields;
        String str4;
        intent.putExtra("ShareType", "ShareType.openGraph");
        FAW faw = this.A03;
        PlatformAppCall platformAppCall = ((AbstractC48668NFv) faw).A01;
        if (platformAppCall != null) {
            str = platformAppCall.A01;
            str2 = platformAppCall.A04;
        } else {
            str = null;
            str2 = null;
        }
        String str5 = null;
        intent.putExtra("attribution", new ComposerAppAttribution(null, str, this.A06, null, str2));
        String str6 = faw.A06;
        int i3 = ((str6 == null || str6.length() == 0) && ((str3 = faw.A09) == null || str3.length() == 0)) ? 0 : 1;
        ArrayList arrayList = faw.A0K;
        if (arrayList != null) {
            i = arrayList.isEmpty() ? 1 : 0;
        }
        int i4 = i ^ 1;
        boolean zA1S = AnonymousClass001.A1S(faw.A0H);
        String str7 = faw.A0A;
        if (str7 != null) {
            i2 = str7.length() == 0 ? 1 : 0;
        }
        int i5 = i2 ^ 1;
        int i6 = i3 + i4 + (zA1S ? 1 : 0) + i5;
        if (i6 != 0) {
            if (i6 != 1) {
                Bundle bundleA00 = N6I.A00(super.A03, "ApplicationError", "Only one of link, photos, video and msg platform content should be specified.");
                AbstractC93744aC.A17(super.A01);
                A03(bundleA00);
                return null;
            }
            if (i3 != 0) {
                FAW faw2 = this.A03;
                if (Platform.stringIsNullOrEmpty(faw2.A09)) {
                    String str8 = faw2.A04;
                    LinksPreview.Media media = new LinksPreview.Media();
                    media.type = "image";
                    media.src = str8;
                    media.previewImage = null;
                    media.artist = null;
                    media.width = 0;
                    media.height = 0;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    String str9 = faw2.A06;
                    String str10 = faw2.A0G;
                    String str11 = faw2.A0E;
                    String str12 = faw2.A03;
                    ImmutableList immutableListM411of = ImmutableList.m411of((Object) media);
                    HashMap mapA0w = AnonymousClass001.A0w();
                    LinksPreview linksPreview = new LinksPreview();
                    linksPreview.href = str9;
                    linksPreview.name = str10;
                    linksPreview.caption = str11;
                    linksPreview.description = str12;
                    linksPreview.media = immutableListM411of;
                    linksPreview.misinformationData = null;
                    linksPreview.properties = mapA0w;
                    linksPreview.shareScrapeData = null;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    intent.putExtra("link", linksPreview);
                    return intent;
                }
                Integer num = C0RG.A00;
                PlatformAppCall platformAppCall2 = ((AbstractC48668NFv) faw2).A01;
                Preconditions.checkNotNull(platformAppCall2);
                String str13 = platformAppCall2.A05;
                PlatformAppCall platformAppCall3 = ((AbstractC48668NFv) faw2).A01;
                messengerPlatformExtensibleShareContentFields = new MessengerPlatformExtensibleShareContentFields(num, num, platformAppCall3 != null ? platformAppCall3.A01 : null, null, null, null, null, null, faw2.A04, faw2.A06, null, null, null, null, faw2.A0C, str13, faw2.A0E, faw2.A0F, faw2.A0G);
                str4 = "ShareType.platformLinkShare";
            } else {
                if (i4 != 0) {
                    ArrayList arrayList2 = this.A03.A0K;
                    Preconditions.checkNotNull(arrayList2);
                    ArrayList<? extends Parcelable> arrayListA0r = C18O.A0r(arrayList2);
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        String strA0h = AnonymousClass001.A0h(it);
                        C5VS c5vsA00 = C5VS.A00();
                        c5vsA00.A09(A04);
                        c5vsA00.A02();
                        Uri uriA04 = null;
                        try {
                            uriA04 = C0C4.A04(strA0h);
                        } catch (SecurityException | UnsupportedOperationException unused) {
                        }
                        Preconditions.checkNotNull(uriA04);
                        c5vsA00.A03(uriA04);
                        arrayListA0r.add(AbstractC93734aB.A0p(c5vsA00));
                    }
                    intent.putParcelableArrayListExtra("media", arrayListA0r);
                    return intent;
                }
                if (zA1S) {
                    N0A n0a = this.A01;
                    Uri uriA042 = null;
                    try {
                        uriA042 = C0C4.A04(this.A03.A0H);
                    } catch (SecurityException | UnsupportedOperationException unused2) {
                    }
                    Preconditions.checkNotNull(uriA042);
                    Uri uriA00 = n0a.A00(uriA042, fbUserSession, A05);
                    ArrayList<? extends Parcelable> arrayListA0u = AnonymousClass001.A0u(1);
                    C5VS c5vsA002 = C5VS.A00();
                    String type = this.A00.getType(uriA00);
                    if (type == null && AnonymousClass001.A1Q(uriA00, "file")) {
                        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                        try {
                            mediaMetadataRetriever.setDataSource(uriA00.getPath());
                            type = mediaMetadataRetriever.extractMetadata(12);
                        } catch (Exception unused3) {
                        } catch (Throwable th) {
                            try {
                                mediaMetadataRetriever.release();
                            } catch (Exception unused4) {
                            }
                            throw th;
                        }
                        try {
                            mediaMetadataRetriever.release();
                        } catch (Exception unused5) {
                        }
                    }
                    c5vsA002.A0x = type;
                    c5vsA002.A09(A04);
                    c5vsA002.A07(C5VO.A0I);
                    c5vsA002.A03(uriA00);
                    arrayListA0u.add(AbstractC93734aB.A0p(c5vsA002));
                    intent.putParcelableArrayListExtra("media", arrayListA0u);
                    return intent;
                }
                if (i5 == 0) {
                    throw AnonymousClass001.A0T("Unexpected share type");
                }
                Integer num2 = C0RG.A00;
                FAW faw3 = this.A03;
                PlatformAppCall platformAppCall4 = ((AbstractC48668NFv) faw3).A01;
                Preconditions.checkNotNull(platformAppCall4);
                String str14 = platformAppCall4.A05;
                PlatformAppCall platformAppCall5 = ((AbstractC48668NFv) faw3).A01;
                if (platformAppCall5 != null) {
                    str5 = platformAppCall5.A01;
                }
                String str15 = str5;
                messengerPlatformExtensibleShareContentFields = new MessengerPlatformExtensibleShareContentFields(GEX.A00(faw3.A0D), num2, str15, faw3.A00, faw3.A01, faw3.A02, null, faw3.A0A, faw3.A04, faw3.A05, faw3.A07, faw3.A08, null, faw3.A0B, faw3.A0C, str14, faw3.A0E, faw3.A0F, faw3.A0G);
                str4 = messengerPlatformExtensibleShareContentFields.A00 == C0RG.A01 ? "ShareType.platformExtensionOpenGraph" : "ShareType.platformExtension";
            }
            intent.putExtra("ShareType", str4);
            intent.putExtra("share_platform_extensible", messengerPlatformExtensibleShareContentFields);
            C27687Czw.A00(messengerPlatformExtensibleShareContentFields);
        }
        return intent;
    }

    @Override // p000X.AbstractC46385LzD
    public String A01() {
        return "share";
    }

    @Override // p000X.AbstractC46385LzD
    public String A02() {
        return "messenger_link_share_dialog";
    }
}

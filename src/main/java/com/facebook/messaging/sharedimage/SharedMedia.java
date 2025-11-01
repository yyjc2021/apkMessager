package com.facebook.messaging.sharedimage;

import android.content.Context;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.photos.service.MediaMessageItem;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.model.MediaUploadResult;
import com.facebook.user.model.UserKey;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.threadview.model.aigenerated.AIGeneratedMetadata;
import com.facebook.xapp.messaging.threadview.model.botresponse.AIImagineMediaInfo;
import com.facebook.xapp.messaging.threadview.model.botresponse.BotResponseMetadata;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.facebook.xapp.messaging.threadview.model.video.VideoAttachment;
import com.facebook.xapp.messaging.threadview.model.wearablesattribution.WearablesAttributionMessageMetadata;
import com.google.common.collect.ImmutableList;
import java.util.Comparator;
import java.util.List;
import p000X.AWL;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC174078Aw;
import p000X.AbstractC187088rA;
import p000X.AbstractC29281Ij;
import p000X.AbstractC93734aB;
import p000X.C0C4;
import p000X.C113925Wb;
import p000X.C113945We;
import p000X.C118395hd;
import p000X.C1296768s;
import p000X.C130726Da;
import p000X.C131006Ej;
import p000X.C140766iF;
import p000X.C186248pg;
import p000X.C186288pk;
import p000X.C18N;
import p000X.C1CO;
import p000X.C1CS;
import p000X.C40881JWk;
import p000X.C54982cl;
import p000X.C58462jc;
import p000X.C5QF;
import p000X.C5VO;
import p000X.C5VS;
import p000X.C5W0;
import p000X.C5WM;
import p000X.C5WY;
import p000X.C5WZ;
import p000X.C69D;
import p000X.C69M;
import p000X.C6BU;
import p000X.C79113lz;
import p000X.C7MC;
import p000X.EnumC113715Vc;
import p000X.EnumC55002cn;
import p000X.GUZ;
import p000X.HT4;
import p000X.InterfaceC164647mX;

/* loaded from: classes5.dex */
public class SharedMedia implements MediaMessageItem, Parcelable {
    public static final Parcelable.Creator CREATOR = new GUZ(44);
    public boolean A00;
    public final int A01;
    public final Message A02;
    public final MediaResource A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final boolean A08;

    public SharedMedia(Message message, MediaResource mediaResource, String str, String str2, String str3, String str4, int i, boolean z) {
        this.A00 = true;
        this.A03 = mediaResource;
        this.A05 = str;
        this.A04 = str2;
        this.A06 = str3;
        this.A07 = str4;
        this.A02 = message;
        this.A08 = z;
        this.A01 = i;
    }

    public static Uri A00(C58462jc c58462jc) {
        Uri uriA04;
        String strA0n;
        String strA0n2;
        HT4 ht4A0J = C18N.A0J(c58462jc, C58462jc.class, -1421463617, -1365349382);
        Uri uriA042 = null;
        if (ht4A0J == null || (strA0n2 = ht4A0J.A0n()) == null) {
            uriA04 = null;
        } else {
            try {
                uriA04 = C0C4.A04(strA0n2);
            } catch (SecurityException | UnsupportedOperationException unused) {
                uriA04 = null;
            }
        }
        HT4 ht4A0J2 = C18N.A0J(c58462jc, C58462jc.class, 1048796968, 1806971141);
        if (ht4A0J2 != null && (strA0n = ht4A0J2.A0n()) != null) {
            try {
                uriA042 = C0C4.A04(strA0n);
            } catch (SecurityException | UnsupportedOperationException unused2) {
            }
        }
        if (uriA04 != null) {
            return uriA04;
        }
        if (uriA042 != null) {
            return uriA042;
        }
        throw new AWL("Animated URL from this gif is missing");
    }

    public static Uri A01(C58462jc c58462jc) {
        String strA0t = c58462jc.A0t(-900783381);
        if (strA0t != null) {
            Uri uriA04 = null;
            try {
                uriA04 = C0C4.A04(strA0t);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            if (uriA04 != null) {
                return uriA04;
            }
        }
        throw new AWL("Media url is missing or invalid");
    }

    public static Uri A02(C58462jc c58462jc) {
        String strA0n;
        HT4 ht4A0J = C18N.A0J(c58462jc, C58462jc.class, 734993873, -113123542);
        if (ht4A0J != null && (strA0n = ht4A0J.A0n()) != null) {
            Uri uriA04 = null;
            try {
                uriA04 = C0C4.A04(strA0n);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            if (uriA04 != null) {
                return uriA04;
            }
        }
        throw new AWL("Thumbnail from this media URL is missing or invalid");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x022a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static SharedMedia A03(ThreadKey threadKey, InterfaceC164647mX interfaceC164647mX, C131006Ej c131006Ej, int i) {
        Photo photoA03;
        int i2;
        boolean z;
        ThreadKey threadKey2;
        BotResponseMetadata botResponseMetadataA0e;
        C69M c69m;
        boolean z2;
        List list;
        boolean z3;
        C130726Da c130726Da;
        boolean z4 = interfaceC164647mX instanceof C5WZ;
        if (!z4 && !(interfaceC164647mX instanceof C113945We) && !(interfaceC164647mX instanceof C6BU)) {
            throw new AWL("Unsupported RenderableMessage type. must be VideoMessage/PhotoMessage/MultiPhotoMessage");
        }
        C5VS c5vsA00 = C5VS.A00();
        if (z4) {
            photoA03 = AbstractC187088rA.A03(interfaceC164647mX, i);
        } else {
            if (!(interfaceC164647mX instanceof C6BU)) {
                C113945We c113945We = (C113945We) interfaceC164647mX;
                VideoAttachment videoAttachment = c113945We.A00;
                C140766iF c140766iF = (C140766iF) c113945We.B09(C140766iF.A02);
                Float f = c140766iF != null ? c140766iF.A00 : null;
                z = videoAttachment.A0M;
                MediaResource mediaResource = videoAttachment.A0E;
                if (mediaResource == null || (threadKey2 = mediaResource.A0K) == null) {
                    threadKey2 = threadKey;
                }
                c5vsA00.A0K = threadKey2;
                c5vsA00.A07(C5VO.A0I);
                c5vsA00.A03(((VideoDataSource) videoAttachment.A00().get(i)).A07);
                c5vsA00.A08 = videoAttachment.A07;
                AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
                c5vsA00.A06 = abstractC187088rA.A02;
                c5vsA00.A0Q = videoAttachment.A0J ? EnumC113715Vc.A04 : EnumC113715Vc.A03;
                c5vsA00.A0F = videoAttachment.A0C;
                c5vsA00.A00 = videoAttachment.A03;
                c5vsA00.A04 = videoAttachment.A06;
                c5vsA00.A0z = abstractC187088rA.A0A;
                String str = videoAttachment.A0G;
                c5vsA00.A0y = str;
                c5vsA00.A16 = z;
                c5vsA00.A0U = new MediaUploadResult(str);
                c5vsA00.A0d = f;
                i2 = 0;
                Comparator comparator = ParticipantInfo.A0S;
                C1CS c1cs = C1CS.A03;
                C79113lz c79113lz = new C79113lz();
                c79113lz.A0C = c1cs;
                AbstractC187088rA abstractC187088rA2 = (AbstractC187088rA) interfaceC164647mX;
                C5W0 c5w0 = abstractC187088rA2.A05;
                String str2 = c5w0.A06;
                c79113lz.A0A = C18N.A0a(str2);
                String str3 = c5w0.A07;
                c79113lz.A0E = str3;
                ParticipantInfo participantInfoA00 = c79113lz.A00();
                String str4 = abstractC187088rA2.A08;
                C54982cl c54982cl = new C54982cl(str4, str4);
                c54982cl.A04 = !z4 ? EnumC55002cn.IMAGE : EnumC55002cn.VIDEO;
                Attachment attachment = new Attachment(c54982cl);
                botResponseMetadataA0e = AbstractC165617oR.A0e(interfaceC164647mX);
                if (botResponseMetadataA0e != null && (list = botResponseMetadataA0e.A0J) != null && list.size() > i) {
                    Long l = ((AIImagineMediaInfo) list.get(i)).A01;
                    c5vsA00.A0j = l != null ? null : l.toString();
                }
                Capabilities capabilities = c131006Ej != null ? c131006Ej.A00 : null;
                C5QF c5qf = new C5QF();
                c5qf.A0D(str4);
                c5qf.A0L = participantInfoA00;
                c5qf.A0V = threadKey2;
                c5qf.A05 = abstractC187088rA2.A02;
                c5qf.A29 = z;
                c5qf.A1q = abstractC187088rA2.A0A;
                c5qf.A0F(ImmutableList.m411of((Object) attachment));
                c5qf.A0H(ImmutableList.m411of((Object) AbstractC93734aB.A0p(c5vsA00)));
                c5qf.A0x = (WearablesAttributionMessageMetadata) interfaceC164647mX.B09(C5WM.A00);
                c5qf.A0o = botResponseMetadataA0e;
                c5qf.A0n = (AIGeneratedMetadata) interfaceC164647mX.B09(C5WY.A00);
                c69m = C69M.A00;
                if (interfaceC164647mX.B09(c69m) == null) {
                    C186248pg c186248pg = (C186248pg) interfaceC164647mX.B09(c69m);
                    c186248pg.getClass();
                    z2 = c186248pg.A00;
                }
                c5qf.A27 = z2;
                c5qf.A0i = capabilities;
                c5qf.A2H = AbstractC174078Aw.A00(interfaceC164647mX);
                return new SharedMedia(AbstractC93734aB.A0g(c5qf), AbstractC93734aB.A0p(c5vsA00), str3, str2, str4, "", i2, false);
            }
            photoA03 = ((C5WZ) ((C7MC) interfaceC164647mX).A00.get(i)).A08();
        }
        if (photoA03 != null) {
            z = photoA03.A0I;
            MediaResource mediaResource2 = photoA03.A06;
            if (mediaResource2 == null || (threadKey2 = mediaResource2.A0K) == null) {
                threadKey2 = threadKey;
            }
            i2 = photoA03.A00;
            c5vsA00.A0K = threadKey2;
            c5vsA00.A02();
            c5vsA00.A0x = photoA03.A0F;
            Uri uriA04 = null;
            try {
                uriA04 = C0C4.A04(photoA03.A0G);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            c5vsA00.A03(uriA04);
            Uri uriA042 = null;
            try {
                uriA042 = C0C4.A04(photoA03.A0H);
            } catch (SecurityException | UnsupportedOperationException unused2) {
            }
            c5vsA00.A0F = uriA042;
            AbstractC187088rA abstractC187088rA3 = (AbstractC187088rA) interfaceC164647mX;
            long j = abstractC187088rA3.A02;
            c5vsA00.A06 = j;
            c5vsA00.A00 = photoA03.A01;
            c5vsA00.A04 = photoA03.A02;
            c5vsA00.A0z = abstractC187088rA3.A0A;
            String str5 = photoA03.A0D;
            c5vsA00.A0y = str5;
            c5vsA00.A16 = z;
            c5vsA00.A0Q = photoA03.A0L ? EnumC113715Vc.A04 : EnumC113715Vc.A03;
            c5vsA00.A0U = new MediaUploadResult(str5);
            C186288pk c186288pkA0U = AbstractC165607oQ.A0U(interfaceC164647mX, C113925Wb.A00);
            String string = null;
            if (c186288pkA0U != null) {
                CharSequence charSequence = (CharSequence) c186288pkA0U.A00;
                if (!AbstractC29281Ij.A0A(charSequence)) {
                    string = charSequence.toString();
                }
            }
            c5vsA00.A0h = string;
            if (threadKey.A15()) {
                z3 = true;
                if (C18N.A1X(C1CO.A08(), 36324634367252247L) && ((c130726Da = (C130726Da) interfaceC164647mX.B09(C69D.A00)) == null || c130726Da.A00 >= j)) {
                    z3 = false;
                }
            } else {
                z3 = photoA03.A0J;
            }
            if (Boolean.valueOf(z3).booleanValue()) {
                boolean z5 = abstractC187088rA3.B09(C1296768s.A00) == null;
                c5vsA00.A14 = z5;
            }
        } else {
            threadKey2 = threadKey;
            z = false;
            i2 = 0;
        }
        Comparator comparator2 = ParticipantInfo.A0S;
        C1CS c1cs2 = C1CS.A03;
        C79113lz c79113lz2 = new C79113lz();
        c79113lz2.A0C = c1cs2;
        AbstractC187088rA abstractC187088rA22 = (AbstractC187088rA) interfaceC164647mX;
        C5W0 c5w02 = abstractC187088rA22.A05;
        String str22 = c5w02.A06;
        c79113lz2.A0A = C18N.A0a(str22);
        String str32 = c5w02.A07;
        c79113lz2.A0E = str32;
        ParticipantInfo participantInfoA002 = c79113lz2.A00();
        String str42 = abstractC187088rA22.A08;
        C54982cl c54982cl2 = new C54982cl(str42, str42);
        c54982cl2.A04 = !z4 ? EnumC55002cn.IMAGE : EnumC55002cn.VIDEO;
        Attachment attachment2 = new Attachment(c54982cl2);
        botResponseMetadataA0e = AbstractC165617oR.A0e(interfaceC164647mX);
        if (botResponseMetadataA0e != null) {
            Long l2 = ((AIImagineMediaInfo) list.get(i)).A01;
            c5vsA00.A0j = l2 != null ? null : l2.toString();
        }
        if (c131006Ej != null) {
        }
        C5QF c5qf2 = new C5QF();
        c5qf2.A0D(str42);
        c5qf2.A0L = participantInfoA002;
        c5qf2.A0V = threadKey2;
        c5qf2.A05 = abstractC187088rA22.A02;
        c5qf2.A29 = z;
        c5qf2.A1q = abstractC187088rA22.A0A;
        c5qf2.A0F(ImmutableList.m411of((Object) attachment2));
        c5qf2.A0H(ImmutableList.m411of((Object) AbstractC93734aB.A0p(c5vsA00)));
        c5qf2.A0x = (WearablesAttributionMessageMetadata) interfaceC164647mX.B09(C5WM.A00);
        c5qf2.A0o = botResponseMetadataA0e;
        c5qf2.A0n = (AIGeneratedMetadata) interfaceC164647mX.B09(C5WY.A00);
        c69m = C69M.A00;
        if (interfaceC164647mX.B09(c69m) == null) {
        }
        c5qf2.A27 = z2;
        c5qf2.A0i = capabilities;
        c5qf2.A2H = AbstractC174078Aw.A00(interfaceC164647mX);
        return new SharedMedia(AbstractC93734aB.A0g(c5qf2), AbstractC93734aB.A0p(c5vsA00), str32, str22, str42, "", i2, false);
    }

    @Override // com.facebook.messaging.photos.service.MediaMessageItem
    public void AEy(Context context, FbUserSession fbUserSession, C40881JWk c40881JWk) {
        c40881JWk.A00(this.A08);
    }

    @Override // com.facebook.messaging.photos.service.MediaMessageItem
    public Uri AsZ() {
        return this.A03.A0G;
    }

    @Override // com.facebook.messaging.photos.service.MediaMessageItem
    public int AuJ() {
        return this.A01;
    }

    @Override // com.facebook.messaging.photos.service.MediaMessageItem
    public String AyR() {
        return this.A03.A02();
    }

    @Override // com.facebook.messaging.photos.service.MediaMessageItem
    public MediaResource Ayd() {
        return this.A03;
    }

    @Override // com.facebook.messaging.photos.service.MediaMessageItem
    public String AzM() {
        return this.A06;
    }

    @Override // com.facebook.messaging.photos.service.MediaMessageItem
    public Message AzZ() {
        return this.A02;
    }

    @Override // com.facebook.messaging.photos.service.MediaMessageItem
    public int B3e() {
        return this.A03.A00;
    }

    @Override // com.facebook.messaging.photos.service.MediaMessageItem
    public int B3h() {
        return this.A03.A04;
    }

    @Override // com.facebook.messaging.photos.service.MediaMessageItem
    public String BDX() {
        return this.A05;
    }

    @Override // com.facebook.messaging.photos.service.MediaMessageItem
    public UserKey BDY() {
        ParticipantInfo participantInfo;
        Message message = this.A02;
        if (message != null && (participantInfo = message.A0L) != null) {
            return participantInfo.A0G;
        }
        String str = this.A04;
        if (str == null) {
            return null;
        }
        return C18N.A0a(str);
    }

    @Override // com.facebook.messaging.photos.service.MediaMessageItem
    public Uri BJV() {
        return this.A03.A0F;
    }

    @Override // com.facebook.messaging.photos.service.MediaMessageItem
    public MediaResource BMD() {
        return null;
    }

    @Override // com.facebook.messaging.photos.service.MediaMessageItem
    public boolean BV8() {
        Message message = this.A02;
        return message != null && C118395hd.A01(message);
    }

    @Override // com.facebook.messaging.photos.service.MediaMessageItem
    public boolean BWc() {
        return this.A03.A15;
    }

    @Override // com.facebook.messaging.photos.service.MediaMessageItem
    public boolean BXn() {
        return this.A00;
    }

    @Override // com.facebook.messaging.photos.service.MediaMessageItem
    public boolean BY4() {
        return this.A03.A0Q == EnumC113715Vc.A04;
    }

    @Override // com.facebook.messaging.photos.service.MediaMessageItem
    public boolean BZv() {
        return this.A03.A0R == C5VO.A0G;
    }

    @Override // com.facebook.messaging.photos.service.MediaMessageItem
    public void CzI() {
        this.A00 = false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        String strA02;
        if (!(obj instanceof SharedMedia)) {
            return false;
        }
        MediaResource mediaResource = ((SharedMedia) obj).A03;
        String strA022 = mediaResource.A02();
        return (strA022 == null || (strA02 = this.A03.A02()) == null) ? mediaResource.A0G.equals(this.A03.A0G) : strA022.equals(strA02);
    }

    public int hashCode() {
        MediaResource mediaResource = this.A03;
        String strA02 = mediaResource.A02();
        return strA02 != null ? strA02.hashCode() : mediaResource.A0G.hashCode();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.A03, i);
        parcel.writeString(this.A05);
        parcel.writeString(this.A04);
        parcel.writeString(this.A06);
        parcel.writeString(this.A07);
        parcel.writeInt(this.A08 ? 1 : 0);
    }

    public SharedMedia(MediaResource mediaResource, String str, String str2, String str3) {
        this(null, mediaResource, str, str2, str3, "", 0, false);
    }
}

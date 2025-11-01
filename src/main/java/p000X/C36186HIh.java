package p000X;

import android.graphics.Bitmap;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.share.Share;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.LoggingOption;
import com.facebook.msys.mci.PlatformLogger;
import com.facebook.sdk.mca.MailboxSDK$EncryptedStickerParams;
import com.facebook.sdk.mca.MailboxSDK$Reply;
import com.facebook.stickers.model.AvatarStickerMetadata;
import com.facebook.stickers.model.Sticker;
import com.facebook.xapp.messaging.composer.broadcast.transportagnostic.sender.xma.StoryReplyMessageSendBinder;
import com.facebook.xapp.messaging.composer.broadcast.transportagnostic.sender.xma.data.SendTamXMAMessageParams;
import com.facebook.xapp.messaging.threadview.model.sticker.StickerPackMetadata;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;

/* renamed from: X.HIh */
/* loaded from: classes7.dex */
public final class C36186HIh extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f2077$t;
    public int A00;
    public final long A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final Object A07;
    public final String A08;
    public final String A09;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C36186HIh(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, String str, String str2, InterfaceC09350Kg interfaceC09350Kg, int i, long j) {
        super(2, interfaceC09350Kg);
        this.f2077$t = i;
        this.A01 = j;
        this.A02 = obj;
        this.A07 = obj2;
        this.A05 = obj3;
        this.A04 = obj4;
        this.A09 = str;
        this.A03 = obj5;
        this.A08 = str2;
        this.A06 = obj6;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        long j;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        String str;
        Object obj6;
        String str2;
        Object obj7;
        int i;
        if (this.f2077$t != 0) {
            obj5 = this.A04;
            obj2 = this.A02;
            obj3 = this.A07;
            obj4 = this.A05;
            j = this.A01;
            obj7 = this.A06;
            str = this.A09;
            str2 = this.A08;
            obj6 = this.A03;
            i = 1;
        } else {
            j = this.A01;
            obj2 = this.A02;
            obj3 = this.A07;
            obj4 = this.A05;
            obj5 = this.A04;
            str = this.A09;
            obj6 = this.A03;
            str2 = this.A08;
            obj7 = this.A06;
            i = 0;
        }
        return new C36186HIh(obj2, obj3, obj4, obj5, obj6, obj7, str, str2, interfaceC09350Kg, i, j);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C36186HIh) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x00e8 A[PHI: r6 r7 r8 r16
      0x00e8: PHI (r6v4 java.lang.String) = (r6v3 java.lang.String), (r6v16 java.lang.String) binds: [B:145:0x00e6, B:127:0x008a] A[DONT_GENERATE, DONT_INLINE]
      0x00e8: PHI (r7v4 java.lang.String) = (r7v3 java.lang.String), (r7v9 java.lang.String) binds: [B:145:0x00e6, B:127:0x008a] A[DONT_GENERATE, DONT_INLINE]
      0x00e8: PHI (r8v5 X.3fy) = (r8v4 X.3fy), (r8v11 X.3fy) binds: [B:145:0x00e6, B:127:0x008a] A[DONT_GENERATE, DONT_INLINE]
      0x00e8: PHI (r16v3 java.lang.String) = (r16v2 java.lang.String), (r16v5 java.lang.String) binds: [B:145:0x00e6, B:127:0x008a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x027e  */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws JSONException, IOException {
        String str;
        InterfaceC76753fy interfaceC76753fy;
        String str2;
        String str3;
        String canonicalPath;
        byte[] bArrArray;
        C148506w7 c148506w7;
        String string;
        String str4;
        Sticker sticker;
        String str5;
        boolean zCtE;
        AvatarStickerMetadata avatarStickerMetadata;
        Object objA00 = obj;
        int i = this.f2077$t;
        C0AY c0ay = C0AY.A02;
        int i2 = this.A00;
        if (i != 0) {
            if (i2 != 0) {
                C0AX.A01(objA00);
            } else {
                C0AX.A01(objA00);
                AbstractC113835Vp.A00((InterfaceC36410HRk) this.A04, "download_sticker_asset_start", C18P.A06(((AbstractC187088rA) this.A02).A0A));
                C148506w7 c148506w72 = (C148506w7) this.A07;
                C32937FfT c32937FfT = (C32937FfT) C273418w.A0D(c148506w72.A0B);
                FbUserSession fbUserSession = c148506w72.A01;
                Sticker sticker2 = (Sticker) this.A05;
                boolean z = c148506w72.A0I;
                this.A00 = 1;
                objA00 = c32937FfT.A00(fbUserSession, sticker2, this, z);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            }
            C46119Lqo c46119Lqo = (C46119Lqo) objA00;
            InterfaceC36410HRk interfaceC36410HRk = (InterfaceC36410HRk) this.A04;
            AbstractC187088rA abstractC187088rA = (AbstractC187088rA) this.A02;
            String str6 = abstractC187088rA.A0A;
            AbstractC113835Vp.A00(interfaceC36410HRk, "download_sticker_asset_end", C18P.A06(str6));
            if (c46119Lqo == null) {
                C148506w7 c148506w73 = (C148506w7) this.A07;
                ((EEN) C273418w.A0D(c148506w73.A03)).A00(c148506w73.A00, 2132023194);
                C273418w.A0G(c148506w73.A09);
                PlatformLogger.platformEventStructuredLoggerFBNEndS2SFlowWithErrorForMedia(this.A01, 0, "sticker_asset_null", null, 0);
            } else {
                C2D2 c2d2 = (C2D2) c46119Lqo.A01;
                String str7 = null;
                if (c2d2 != null) {
                    interfaceC76753fy = (InterfaceC76753fy) c2d2.A09();
                    if (interfaceC76753fy != null) {
                        str2 = c46119Lqo.A03;
                        str3 = c46119Lqo.A05;
                        C24750yX.A0H(str2, 1, str3);
                        File fileA08 = ((L9S) C272118f.A01(131280)).A08(C0RG.A00, AbstractC10760Rg.A0k("act_media", "_", str2), GQ4.A00(str3));
                        if (fileA08 == null) {
                            fileA08 = null;
                        } else {
                            try {
                                byte[] bArr = new byte[interfaceC76753fy.size()];
                                interfaceC76753fy.read(0, bArr, 0, interfaceC76753fy.size());
                                FileOutputStream fileOutputStream = new FileOutputStream(fileA08);
                                try {
                                    fileOutputStream.write(bArr);
                                    fileOutputStream.close();
                                } finally {
                                }
                            } catch (IOException unused) {
                                fileA08 = null;
                            }
                        }
                        if (fileA08 != null) {
                            canonicalPath = fileA08.getCanonicalPath();
                            if (canonicalPath == null) {
                                bArrArray = null;
                            } else {
                                Bitmap bitmap = (Bitmap) c46119Lqo.A00;
                                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmap.getRowBytes() * bitmap.getHeight());
                                bitmap.copyPixelsToBuffer(byteBufferAllocate);
                                bArrArray = byteBufferAllocate.array();
                            }
                            c148506w7 = (C148506w7) this.A07;
                            if (c148506w7.A0J) {
                                string = null;
                            } else {
                                Sticker sticker3 = (Sticker) this.A05;
                                EZR ezr = new EZR();
                                String str8 = sticker3.A0F;
                                C24750yX.A0G(str8, 0);
                                try {
                                    AbstractC93734aB.A1O(ezr, str8, AbstractC93724aA.A00(102));
                                } catch (JSONException unused2) {
                                }
                                C273418w.A0G(c148506w7.A04);
                                ezr.A08("sticker_id", sticker3.A0D);
                                StickerPackMetadata stickerPackMetadata = (StickerPackMetadata) abstractC187088rA.B09(C5WU.A00);
                                if (stickerPackMetadata != null) {
                                    Integer num = stickerPackMetadata.A01;
                                    if (num != null) {
                                        ezr.A08("avatar_style", AbstractC141356jR.A00(num));
                                    }
                                    Long l = stickerPackMetadata.A02;
                                    if (l != null) {
                                        ezr.A07(AbstractC93724aA.A00(981), l);
                                    }
                                }
                                AbstractC272018e.A05(68981);
                                if (C18N.A1X(C1CO.A03(), 72342633837503453L) && (avatarStickerMetadata = sticker3.A0B) != null) {
                                    ezr.A04(AbstractC93724aA.A00(380), Boolean.valueOf(avatarStickerMetadata.A04));
                                    ezr.A08("media_template_key_id", avatarStickerMetadata.A01);
                                }
                                EES ees = new EES();
                                try {
                                    AbstractC93734aB.A1O(ees, ezr.A00, "sticker");
                                } catch (JSONException unused3) {
                                }
                                string = new C113765Vi(ees.A00).A01.toString();
                            }
                            String strA00 = c148506w7.A0E.A00(abstractC187088rA);
                            if (str6 != null) {
                                AbstractC113835Vp.A00(interfaceC36410HRk, AbstractC93724aA.A00(272), str6.hashCode());
                                c148506w7.A0G.AWc(C2ZY.A07, C24750yX.A03(c46119Lqo.A02), str6);
                            }
                            str4 = abstractC187088rA.A09;
                            if (str4 != null) {
                                c148506w7.A0D.A02(c148506w7.A00, (ThreadKey) this.A06, new Long(this.A01), str4, false);
                            }
                            if (interfaceC76753fy != null) {
                                C2D2.A04(c2d2);
                            }
                            String str9 = c46119Lqo.A04;
                            String str10 = c46119Lqo.A06;
                            String string2 = c46119Lqo.A02.toString();
                            Bitmap bitmap2 = (Bitmap) c46119Lqo.A00;
                            MailboxSDK$EncryptedStickerParams mailboxSDK$EncryptedStickerParams = new MailboxSDK$EncryptedStickerParams(str9, str10, string2, str2, str3, new Integer(bitmap2.getHeight()), new Integer(bitmap2.getWidth()));
                            sticker = (Sticker) this.A05;
                            str5 = sticker.A0F;
                            if (str5 != null && !AbstractC18130li.A0Q(str5) && AbstractC188278uD.A00(str5)) {
                                str7 = sticker.A0E;
                            }
                            mailboxSDK$EncryptedStickerParams.stickerMustacheText = str7;
                            mailboxSDK$EncryptedStickerParams.stickerAccessibilityLabel = sticker.A0E;
                            C877146l c877146l = (C877146l) C273418w.A0D(c148506w7.A06);
                            C112785Qg c112785Qg = (C112785Qg) C273418w.A0D(c148506w7.A08);
                            ThreadKey threadKey = (ThreadKey) this.A06;
                            String strA01 = c112785Qg.A01(threadKey);
                            MailboxSDK$Reply mailboxSDK$ReplyA00 = C81I.A00.A00(abstractC187088rA);
                            LoggingOption loggingOptionA00 = C148506w7.A00(threadKey, (C51R) this.A03, c148506w7, abstractC187088rA, new Long(this.A01), this.A09, this.A08);
                            InterfaceExecutorC879147r interfaceExecutorC879147rARm = c877146l.mMailboxApiHandleMetaProvider.ARm(0);
                            C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
                            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                            int iA03 = AbstractC62092re.A03(c1070751eA07, "sendStickerPackAttachmentMessageWithThreadIdentifier");
                            zCtE = interfaceExecutorC879147rARm.CtE(new C35665Gxo(mailboxFutureImplA04, c1070751eA07, AbstractC1070851f.A01(loggingOptionA00), mailboxSDK$EncryptedStickerParams, mailboxSDK$ReplyA00, c877146l, strA01, canonicalPath, string, strA00, bArrArray, iA03));
                            if (!zCtE) {
                                c1070751eA07.cancel(false);
                                mailboxFutureImplA04.cancel(false);
                            }
                            C18N.A1U(zCtE, iA03);
                            C5Qk c5Qk = new C5Qk(c1070751eA07, mailboxFutureImplA04);
                            c5Qk.A00(EDK.A01(abstractC187088rA, interfaceC36410HRk, 74));
                            c5Qk.A01.addResultCallback(new C22463Am3(sticker, c148506w7, 79));
                        }
                        canonicalPath = null;
                        Bitmap bitmap3 = (Bitmap) c46119Lqo.A00;
                        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(bitmap3.getRowBytes() * bitmap3.getHeight());
                        bitmap3.copyPixelsToBuffer(byteBufferAllocate2);
                        bArrArray = byteBufferAllocate2.array();
                        c148506w7 = (C148506w7) this.A07;
                        if (c148506w7.A0J) {
                        }
                        String strA002 = c148506w7.A0E.A00(abstractC187088rA);
                        if (str6 != null) {
                        }
                        str4 = abstractC187088rA.A09;
                        if (str4 != null) {
                        }
                        if (interfaceC76753fy != null) {
                        }
                        String str92 = c46119Lqo.A04;
                        String str102 = c46119Lqo.A06;
                        String string22 = c46119Lqo.A02.toString();
                        Bitmap bitmap22 = (Bitmap) c46119Lqo.A00;
                        MailboxSDK$EncryptedStickerParams mailboxSDK$EncryptedStickerParams2 = new MailboxSDK$EncryptedStickerParams(str92, str102, string22, str2, str3, new Integer(bitmap22.getHeight()), new Integer(bitmap22.getWidth()));
                        sticker = (Sticker) this.A05;
                        str5 = sticker.A0F;
                        if (str5 != null) {
                            str7 = sticker.A0E;
                        }
                        mailboxSDK$EncryptedStickerParams2.stickerMustacheText = str7;
                        mailboxSDK$EncryptedStickerParams2.stickerAccessibilityLabel = sticker.A0E;
                        C877146l c877146l2 = (C877146l) C273418w.A0D(c148506w7.A06);
                        C112785Qg c112785Qg2 = (C112785Qg) C273418w.A0D(c148506w7.A08);
                        ThreadKey threadKey2 = (ThreadKey) this.A06;
                        String strA012 = c112785Qg2.A01(threadKey2);
                        MailboxSDK$Reply mailboxSDK$ReplyA002 = C81I.A00.A00(abstractC187088rA);
                        LoggingOption loggingOptionA002 = C148506w7.A00(threadKey2, (C51R) this.A03, c148506w7, abstractC187088rA, new Long(this.A01), this.A09, this.A08);
                        InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = c877146l2.mMailboxApiHandleMetaProvider.ARm(0);
                        C1070751e c1070751eA072 = AbstractC62092re.A07(interfaceExecutorC879147rARm2);
                        MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rARm2);
                        int iA032 = AbstractC62092re.A03(c1070751eA072, "sendStickerPackAttachmentMessageWithThreadIdentifier");
                        zCtE = interfaceExecutorC879147rARm2.CtE(new C35665Gxo(mailboxFutureImplA042, c1070751eA072, AbstractC1070851f.A01(loggingOptionA002), mailboxSDK$EncryptedStickerParams2, mailboxSDK$ReplyA002, c877146l2, strA012, canonicalPath, string, strA002, bArrArray, iA032));
                        if (!zCtE) {
                        }
                        C18N.A1U(zCtE, iA032);
                        C5Qk c5Qk2 = new C5Qk(c1070751eA072, mailboxFutureImplA042);
                        c5Qk2.A00(EDK.A01(abstractC187088rA, interfaceC36410HRk, 74));
                        c5Qk2.A01.addResultCallback(new C22463Am3(sticker, c148506w7, 79));
                    }
                } else {
                    interfaceC76753fy = null;
                }
                GQ4 gq4 = GQ4.A00;
                Bitmap bitmap4 = (Bitmap) c46119Lqo.A00;
                str2 = c46119Lqo.A03;
                str3 = c46119Lqo.A05;
                File fileA01 = gq4.A01(bitmap4, str2, str3, "act_media");
                if (fileA01 != null) {
                    canonicalPath = fileA01.getCanonicalPath();
                    if (canonicalPath == null) {
                    }
                    c148506w7 = (C148506w7) this.A07;
                    if (c148506w7.A0J) {
                    }
                    String strA0022 = c148506w7.A0E.A00(abstractC187088rA);
                    if (str6 != null) {
                    }
                    str4 = abstractC187088rA.A09;
                    if (str4 != null) {
                    }
                    if (interfaceC76753fy != null) {
                    }
                    String str922 = c46119Lqo.A04;
                    String str1022 = c46119Lqo.A06;
                    String string222 = c46119Lqo.A02.toString();
                    Bitmap bitmap222 = (Bitmap) c46119Lqo.A00;
                    MailboxSDK$EncryptedStickerParams mailboxSDK$EncryptedStickerParams22 = new MailboxSDK$EncryptedStickerParams(str922, str1022, string222, str2, str3, new Integer(bitmap222.getHeight()), new Integer(bitmap222.getWidth()));
                    sticker = (Sticker) this.A05;
                    str5 = sticker.A0F;
                    if (str5 != null) {
                    }
                    mailboxSDK$EncryptedStickerParams22.stickerMustacheText = str7;
                    mailboxSDK$EncryptedStickerParams22.stickerAccessibilityLabel = sticker.A0E;
                    C877146l c877146l22 = (C877146l) C273418w.A0D(c148506w7.A06);
                    C112785Qg c112785Qg22 = (C112785Qg) C273418w.A0D(c148506w7.A08);
                    ThreadKey threadKey22 = (ThreadKey) this.A06;
                    String strA0122 = c112785Qg22.A01(threadKey22);
                    MailboxSDK$Reply mailboxSDK$ReplyA0022 = C81I.A00.A00(abstractC187088rA);
                    LoggingOption loggingOptionA0022 = C148506w7.A00(threadKey22, (C51R) this.A03, c148506w7, abstractC187088rA, new Long(this.A01), this.A09, this.A08);
                    InterfaceExecutorC879147r interfaceExecutorC879147rARm22 = c877146l22.mMailboxApiHandleMetaProvider.ARm(0);
                    C1070751e c1070751eA0722 = AbstractC62092re.A07(interfaceExecutorC879147rARm22);
                    MailboxFutureImpl mailboxFutureImplA0422 = AbstractC62092re.A04(interfaceExecutorC879147rARm22);
                    int iA0322 = AbstractC62092re.A03(c1070751eA0722, "sendStickerPackAttachmentMessageWithThreadIdentifier");
                    zCtE = interfaceExecutorC879147rARm22.CtE(new C35665Gxo(mailboxFutureImplA0422, c1070751eA0722, AbstractC1070851f.A01(loggingOptionA0022), mailboxSDK$EncryptedStickerParams22, mailboxSDK$ReplyA0022, c877146l22, strA0122, canonicalPath, string, strA0022, bArrArray, iA0322));
                    if (!zCtE) {
                    }
                    C18N.A1U(zCtE, iA0322);
                    C5Qk c5Qk22 = new C5Qk(c1070751eA0722, mailboxFutureImplA0422);
                    c5Qk22.A00(EDK.A01(abstractC187088rA, interfaceC36410HRk, 74));
                    c5Qk22.A01.addResultCallback(new C22463Am3(sticker, c148506w7, 79));
                }
                canonicalPath = null;
                Bitmap bitmap32 = (Bitmap) c46119Lqo.A00;
                ByteBuffer byteBufferAllocate22 = ByteBuffer.allocate(bitmap32.getRowBytes() * bitmap32.getHeight());
                bitmap32.copyPixelsToBuffer(byteBufferAllocate22);
                bArrArray = byteBufferAllocate22.array();
                c148506w7 = (C148506w7) this.A07;
                if (c148506w7.A0J) {
                }
                String strA00222 = c148506w7.A0E.A00(abstractC187088rA);
                if (str6 != null) {
                }
                str4 = abstractC187088rA.A09;
                if (str4 != null) {
                }
                if (interfaceC76753fy != null) {
                }
                String str9222 = c46119Lqo.A04;
                String str10222 = c46119Lqo.A06;
                String string2222 = c46119Lqo.A02.toString();
                Bitmap bitmap2222 = (Bitmap) c46119Lqo.A00;
                MailboxSDK$EncryptedStickerParams mailboxSDK$EncryptedStickerParams222 = new MailboxSDK$EncryptedStickerParams(str9222, str10222, string2222, str2, str3, new Integer(bitmap2222.getHeight()), new Integer(bitmap2222.getWidth()));
                sticker = (Sticker) this.A05;
                str5 = sticker.A0F;
                if (str5 != null) {
                }
                mailboxSDK$EncryptedStickerParams222.stickerMustacheText = str7;
                mailboxSDK$EncryptedStickerParams222.stickerAccessibilityLabel = sticker.A0E;
                C877146l c877146l222 = (C877146l) C273418w.A0D(c148506w7.A06);
                C112785Qg c112785Qg222 = (C112785Qg) C273418w.A0D(c148506w7.A08);
                ThreadKey threadKey222 = (ThreadKey) this.A06;
                String strA01222 = c112785Qg222.A01(threadKey222);
                MailboxSDK$Reply mailboxSDK$ReplyA00222 = C81I.A00.A00(abstractC187088rA);
                LoggingOption loggingOptionA00222 = C148506w7.A00(threadKey222, (C51R) this.A03, c148506w7, abstractC187088rA, new Long(this.A01), this.A09, this.A08);
                InterfaceExecutorC879147r interfaceExecutorC879147rARm222 = c877146l222.mMailboxApiHandleMetaProvider.ARm(0);
                C1070751e c1070751eA07222 = AbstractC62092re.A07(interfaceExecutorC879147rARm222);
                MailboxFutureImpl mailboxFutureImplA04222 = AbstractC62092re.A04(interfaceExecutorC879147rARm222);
                int iA03222 = AbstractC62092re.A03(c1070751eA07222, "sendStickerPackAttachmentMessageWithThreadIdentifier");
                zCtE = interfaceExecutorC879147rARm222.CtE(new C35665Gxo(mailboxFutureImplA04222, c1070751eA07222, AbstractC1070851f.A01(loggingOptionA00222), mailboxSDK$EncryptedStickerParams222, mailboxSDK$ReplyA00222, c877146l222, strA01222, canonicalPath, string, strA00222, bArrArray, iA03222));
                if (!zCtE) {
                }
                C18N.A1U(zCtE, iA03222);
                C5Qk c5Qk222 = new C5Qk(c1070751eA07222, mailboxFutureImplA04222);
                c5Qk222.A00(EDK.A01(abstractC187088rA, interfaceC36410HRk, 74));
                c5Qk222.A01.addResultCallback(new C22463Am3(sticker, c148506w7, 79));
            }
        } else if (i2 != 0) {
            C0AX.A01(objA00);
        } else {
            C0AX.A01(objA00);
            C273418w c273418w = (C273418w) this.A06;
            CallerContext callerContext = C34672GdQ.A06;
            StoryReplyMessageSendBinder storyReplyMessageSendBinder = (StoryReplyMessageSendBinder) C273418w.A0D(c273418w);
            long j = this.A01;
            List list = (List) this.A02;
            ((Number) C18N.A0p(list)).longValue();
            long jA08 = ECI.A08(list, 1);
            SendTamXMAMessageParams sendTamXMAMessageParams = (SendTamXMAMessageParams) this.A07;
            Sticker sticker4 = (Sticker) this.A05;
            Share share = (Share) this.A04;
            if (share == null || (str = share.A0J) == null) {
                str = this.A09;
            }
            String str11 = share != null ? share.A0E : null;
            FbUserSession fbUserSession2 = (FbUserSession) this.A03;
            String str12 = this.A08;
            this.A00 = 1;
            if (storyReplyMessageSendBinder.A00(fbUserSession2, sticker4, sendTamXMAMessageParams, str, str11, str12, this, j, jA08) == c0ay) {
                return c0ay;
            }
        }
        return C0Es.A00;
    }
}

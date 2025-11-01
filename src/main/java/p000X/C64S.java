package p000X;

import android.content.Context;
import android.graphics.Paint;
import android.net.Uri;
import com.facebook.acra.anr.processmonitor.detector.ProcessErrorMonitorANRDetector;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.attachments.ImageAttachmentUris;
import com.facebook.messaging.attachments.VideoAttachmentData;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.montage.forked.viewer.model.StoryBackgroundInfo;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.montagemetadata.MontageMetadata;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.stickers.model.Sticker;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* renamed from: X.64S, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C64S implements CallerContextable {
    public static final String __redex_internal_original_name = "MontageTileController";
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public Context A04;
    public FbUserSession A05;
    public CallerContext A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C83343tv A0B;
    public C82883ss A0C;
    public Message A0D;
    public C51432Pj A0E;
    public MontageCard A0F;
    public InterfaceC164727mf A0G;
    public InterfaceC162407ig A0H;
    public C64T A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public Integer A0M;

    private final AbstractC36457HTv A00(String str) {
        C64T c64t = this.A0I;
        int i = this.A00;
        boolean z = this.A0J;
        if (i == 0) {
            int i2 = 2;
            boolean z2 = false;
            if (z) {
                i2 = 0;
                z2 = true;
            }
            return new C67A(c64t, str, i2, z2);
        }
        if (i != 2) {
            if (i == 3) {
                C154177Ie c154177Ie = new C154177Ie();
                c154177Ie.A01 = 5;
                c154177Ie.A00 = 2;
                c154177Ie.A02 = ProcessErrorMonitorANRDetector.START_DELAY_MS;
                c154177Ie.A03 = new Paint(1);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c154177Ie;
            }
        } else if (z) {
            return new C67A(c64t, str, 1, true);
        }
        return null;
    }

    private final C2CD A01(Uri uri) {
        int i;
        C2F8 c2f8A01 = C2F8.A01(uri);
        c2f8A01.A0C = A00(C24750yX.A03(uri));
        C112745Qc c112745Qc = new C112745Qc();
        c112745Qc.A08 = true;
        c112745Qc.A0A = true;
        c2f8A01.A04 = new C82713sZ(c112745Qc);
        int i2 = this.A03;
        if (i2 > 0 && (i = this.A02) > 0) {
            c2f8A01.A06 = new C78303kQ(i2, i, 2048.0f, 0.6666667f);
        }
        return c2f8A01.A04();
    }

    private final void A02() {
        C53G c53g;
        InterfaceC164727mf interfaceC164727mf = this.A0G;
        C53F c53fAsT = interfaceC164727mf.AsT();
        if (c53fAsT.A01 == 0) {
            c53g = new C53G(c53fAsT);
            c53g.A01 = 500;
        } else {
            c53g = null;
        }
        if (((HTG) c53fAsT).A05 == null) {
            if (c53g == null) {
                c53g = new C53G(c53fAsT);
            }
            ((HTF) c53g).A05 = C53U.A00(this.A04.getResources().getDimensionPixelSize(2132344832));
        }
        if (c53fAsT.A0B != null || c53fAsT.A03 != 0 || c53fAsT.A0I != null) {
            if (c53g == null) {
                c53g = new C53G(c53fAsT);
            }
            c53g.A03(this.A01);
        } else if (c53g == null) {
            return;
        }
        interfaceC164727mf.Czv(new C53F(c53g));
    }

    private final void A03(int i) {
        Integer num = this.A0M;
        if (num == null || num.intValue() != i) {
            InterfaceC164727mf interfaceC164727mf = this.A0G;
            C53G c53g = new C53G(interfaceC164727mf.AsT());
            c53g.A03(i);
            interfaceC164727mf.Czv(new C53F(c53g));
            this.A0M = Integer.valueOf(i);
        }
    }

    private final void A04(FbUserSession fbUserSession, String str) {
        if (str != null) {
            A07(this.A0G);
            Sticker stickerA02 = ((C139266fc) C1C7.A05(fbUserSession, 66663)).A02(str);
            if (stickerA02 != null) {
                A08(this, stickerA02);
                return;
            }
            SettableFuture settableFutureA01 = ((C143066mV) C273418w.A0D(this.A07)).A01(fbUserSession, str);
            C273418w.A0J(this.A0A, new C30202ECv(this, fbUserSession, 3), settableFutureA01);
        }
    }

    public static final void A05(JZA jza, C53V c53v, C64S c64s) {
        c64s.A02();
        InterfaceC164727mf interfaceC164727mf = c64s.A0G;
        C53G c53g = new C53G(interfaceC164727mf.AsT());
        if (c53v == null) {
            c53v = C53U.A00(c64s.A04.getResources().getDimensionPixelSize(2132344832));
        }
        ((HTF) c53g).A05 = c53v;
        ((HTF) c53g).A04 = jza;
        interfaceC164727mf.Czv(new C53F(c53g));
    }

    private final void A06(VideoAttachmentData videoAttachmentData) {
        Uri uri;
        InterfaceC164727mf interfaceC164727mf = this.A0G;
        A07(interfaceC164727mf);
        if (videoAttachmentData == null || (uri = videoAttachmentData.A0F) == null) {
            this.A0G.Crt();
            return;
        }
        C2CD c2cdA01 = A01(uri);
        interfaceC164727mf.Cwx(this.A06);
        interfaceC164727mf.Czx(C53Y.A01(c2cdA01));
    }

    public static void A07(InterfaceC164727mf interfaceC164727mf) {
        C53G c53g = new C53G(interfaceC164727mf.AsT());
        c53g.A01(InterfaceC84623wX.A01);
        interfaceC164727mf.Czv(new C53F(c53g));
    }

    public static final void A08(C64S c64s, Sticker sticker) {
        C2CD[] c2cdArrA08 = ((C143076mW) C273418w.A0D(c64s.A09)).A08(sticker);
        if (c2cdArrA08 != null) {
            if (c64s.A03 > 0 && c64s.A02 > 0) {
                int length = c2cdArrA08.length;
                C2CD[] c2cdArr = new C2CD[length];
                for (int i = 0; i < length; i++) {
                    C2CD c2cd = c2cdArrA08[i];
                    C2F8 c2f8A02 = C2F8.A02(c2cd);
                    c2f8A02.A06 = new C78303kQ(c64s.A03, c64s.A02, 2048.0f, 0.6666667f);
                    String string = c2cd.A05.toString();
                    if (string == null) {
                        throw AnonymousClass001.A0O();
                    }
                    c2f8A02.A0C = c64s.A00(string);
                    c2cdArr[i] = c2f8A02.A04();
                }
                c2cdArrA08 = c2cdArr;
            }
            if (c2cdArrA08.length != 0) {
                InterfaceC164727mf interfaceC164727mf = c64s.A0G;
                interfaceC164727mf.Cwx(c64s.A06);
                interfaceC164727mf.Czx(C53Y.A00(c2cdArrA08));
                return;
            }
        }
        C18960nH.A0B(C64S.class, "There is no uri associate with sticker %s.", sticker.A0D);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A09(ImmutableList immutableList) {
        InterfaceC162197iL interfaceC162197iLA00;
        Uri uri;
        InterfaceC164727mf interfaceC164727mf = this.A0G;
        A07(interfaceC164727mf);
        if (!immutableList.isEmpty()) {
            ImageAttachmentData imageAttachmentData = (ImageAttachmentData) immutableList.get(0);
            C24750yX.A0F(imageAttachmentData);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            MediaResource mediaResource = imageAttachmentData.A09;
            if (mediaResource != null) {
                Uri uri2 = mediaResource.A0G;
                MediaResource mediaResource2 = mediaResource.A0S;
                Uri uri3 = mediaResource2 != null ? mediaResource2.A0G : null;
                if (uri2 != null) {
                    arrayListA0t.add(A01(uri2));
                    if (uri3 != null) {
                        arrayListA0t.add(A01(uri3));
                    }
                }
            }
            C2CD c2cdA00 = EJP.A00(imageAttachmentData);
            if (c2cdA00 != null) {
                Uri uri4 = c2cdA00.A05;
                C24750yX.A0C(uri4);
                arrayListA0t.add(A01(uri4));
            }
            ImageAttachmentUris imageAttachmentUris = imageAttachmentData.A06;
            if (imageAttachmentUris != null && ((uri = imageAttachmentUris.A04) != null || (uri = imageAttachmentUris.A01) != null)) {
                Uri uri5 = C2F8.A01(uri).A04().A05;
                C24750yX.A0C(uri5);
                arrayListA0t.add(A01(uri5));
            }
            C2CD[] c2cdArr = (C2CD[]) arrayListA0t.toArray(new C2CD[0]);
            if (c2cdArr.length > 0) {
                if (mediaResource != null) {
                    Uri uri6 = mediaResource.A0F;
                    interfaceC162197iLA00 = (mediaResource.A0R != C5VO.A03 || uri6 == null) ? C53Y.A00(c2cdArr) : C53Y.A01(A01(uri6));
                }
                interfaceC164727mf.Czx(interfaceC162197iLA00);
                return;
            }
        }
        this.A0G.Crt();
    }

    private final void A0A(ImmutableMap immutableMap, String str) {
        String str2;
        if (AbstractC18130li.A0Q(str) || this.A03 <= 0 || this.A02 <= 0 || (str2 = (String) immutableMap.get(ECE.A00(611))) == null || str2.length() == 0) {
            this.A0G.Crt();
            return;
        }
        InterfaceC164727mf interfaceC164727mf = this.A0G;
        interfaceC164727mf.Cwx(this.A06);
        interfaceC164727mf.Czx(C5LL.A02(str2, null));
    }

    private final void A0B(String str) {
        if (str == null || AbstractC18130li.A0Q(str) || this.A03 <= 0 || this.A02 <= 0) {
            this.A0G.Crt();
            return;
        }
        C2F8 c2f8A00 = C2F8.A00(C01892.msgr_ic_add);
        C64T c64t = this.A0I;
        InterfaceC164727mf interfaceC164727mf = this.A0G;
        Context context = interfaceC164727mf.getContext();
        int i = this.A03;
        int i2 = this.A02;
        boolean z = this.A0J;
        C24750yX.A0G(context, 0);
        c2f8A00.A0C = new C67B(context, c64t, str, i, i2, z);
        C2CD c2cdA04 = c2f8A00.A04();
        interfaceC164727mf.Cwx(this.A06);
        interfaceC164727mf.Czx(C53Y.A01(c2cdA04));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0C(FbUserSession fbUserSession, Message message) {
        int i;
        boolean z;
        int iA03;
        StoryBackgroundInfo storyBackgroundInfo;
        Message message2;
        MontageMetadata montageMetadata;
        int i2 = this.A00;
        if (message == null || (montageMetadata = message.A0X) == null) {
            i = 0;
        } else {
            C31442Emh c31442Emh = montageMetadata.A06;
            i = 3;
            if (c31442Emh == null) {
            }
        }
        this.A00 = i;
        if (this.A0L) {
            this.A0L = false;
            InterfaceC162407ig interfaceC162407ig = this.A0H;
            if (interfaceC162407ig != null) {
                interfaceC162407ig.CUD();
            }
        }
        if (!this.A0K) {
            z = i2 != this.A00;
        }
        if (message == null) {
            this.A0D = null;
            this.A0J = false;
            this.A0G.Crt();
            return;
        }
        if (!z && (message2 = this.A0D) != null && AbstractC18140lj.A0c(message2.A1f, message.A1f, false) && false == this.A0J && message2.A04() == message.A04()) {
            return;
        }
        this.A0D = message;
        this.A0J = false;
        A02();
        MontageMetadata montageMetadata2 = message.A0X;
        if (montageMetadata2 == null || (storyBackgroundInfo = montageMetadata2.A03) == null) {
            iA03 = this.A01;
        } else {
            ImmutableList immutableList = storyBackgroundInfo.A00;
            iA03 = C0DG.A03(immutableList != null ? (String) immutableList.get(0) : null, this.A01);
        }
        A03(iA03);
        String strA13 = AbstractC93734aB.A13(message);
        if (this.A0E.A00 == C02P.A0X) {
            ImmutableMap immutableMap = message.A1C;
            CharSequence charSequence = (CharSequence) immutableMap.get("montage_reply_preview_story_id");
            if (charSequence == null || charSequence.length() == 0 || strA13 == null) {
                C4DA c4daA00 = C82883ss.A00(this.A0C, message);
                C24750yX.A0C(c4daA00);
                int iOrdinal = c4daA00.ordinal();
                if (iOrdinal == 6) {
                    ImmutableList immutableListA0E = this.A0B.A0E(message);
                    C24750yX.A0C(immutableListA0E);
                    A09(immutableListA0E);
                } else if (iOrdinal == 8) {
                    A06(this.A0B.A0C(message));
                } else if (iOrdinal == 5) {
                    A04(fbUserSession, message.A1w);
                } else if (iOrdinal != 10) {
                    this.A0G.Crt();
                } else {
                    A0B(strA13);
                }
            } else {
                A0A(immutableMap, strA13);
            }
        }
        InterfaceC162407ig interfaceC162407ig2 = this.A0H;
        if (interfaceC162407ig2 != null) {
            interfaceC162407ig2.CUD();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0D(FbUserSession fbUserSession, MontageCard montageCard, boolean z, boolean z2) {
        int i;
        boolean z3;
        StoryBackgroundInfo storyBackgroundInfo;
        C24750yX.A0G(fbUserSession, 4);
        int i2 = this.A00;
        MontageMetadata montageMetadata = montageCard.A0A;
        if (montageMetadata != null) {
            i = montageMetadata.A06 == null ? !z2 ? 1 : 0 : 3;
        }
        this.A00 = i;
        if (this.A0L != z) {
            this.A0L = z;
            InterfaceC162407ig interfaceC162407ig = this.A0H;
            if (interfaceC162407ig != null) {
                interfaceC162407ig.CUD();
            }
        }
        if (!this.A0K) {
            z3 = i2 != this.A00;
        }
        if (!z3) {
            MontageCard montageCard2 = this.A0F;
            if (AbstractC18140lj.A0c(montageCard2 != null ? montageCard2.A0G : null, montageCard.A0G, false) && z == this.A0J && montageCard2 != null && montageCard2.A02 == montageCard.A02) {
                return;
            }
        }
        this.A0F = montageCard;
        this.A0J = z;
        A02();
        if (montageMetadata == null || (storyBackgroundInfo = montageMetadata.A03) == null) {
            A03(this.A01);
        } else {
            ImmutableList immutableList = storyBackgroundInfo.A00;
            A03(C0DG.A03(immutableList != null ? C18N.A0w(immutableList, 0) : null, this.A01));
        }
        ImmutableMap immutableMap = montageCard.A0E;
        String str = immutableMap != null ? (String) immutableMap.get("montage_reply_preview_story_id") : null;
        boolean z4 = str == null || str.length() == 0;
        String str2 = montageCard.A0M;
        if (this.A0E.A00 != C02P.A0X || immutableMap == null || str2 == null || z4) {
            int iOrdinal = montageCard.A07.ordinal();
            if (iOrdinal == 0) {
                A09(((C64M) C273418w.A0D(this.A08)).A01(fbUserSession, montageCard));
            } else if (iOrdinal == 2) {
                A06(((C64M) C273418w.A0D(this.A08)).A00(fbUserSession, montageCard));
            } else if (iOrdinal == 3) {
                A04(fbUserSession, montageCard.A0L);
            } else if (iOrdinal != 4) {
                this.A0G.Crt();
            } else {
                A0B(str2);
            }
        } else {
            A0A(immutableMap, str2);
        }
        InterfaceC162407ig interfaceC162407ig2 = this.A0H;
        if (interfaceC162407ig2 != null) {
            interfaceC162407ig2.CUD();
        }
    }
}

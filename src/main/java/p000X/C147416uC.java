package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.fbavatar.config.AvatarConfigRepository;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.p116ui.emoji.model.BasicEmoji;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.stickers.model.Sticker;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.datasource.event.DataSourceComposerEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.hotlike.event.HotLikeSendEvent;
import com.facebook.xapp.messaging.composer.send.event.SendMessageEvent;
import com.facebook.xapp.messaging.threadview.model.sticker.StickerPackMetadata;
import com.google.common.base.Preconditions;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;

/* renamed from: X.6uC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C147416uC implements InterfaceC164527mK {
    public C0M4 A00;
    public HashSet A01;
    public boolean A02;
    public final int A03;
    public final Drawable A04;
    public final FbUserSession A05;
    public final C113775Vj A06;
    public final Emoji A07;
    public final String A08;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Integer, java.lang.Number] */
    /* JADX WARN: Type inference failed for: r0v7, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r0v9, types: [com.facebook.auth.usersession.FbUserSession] */
    public C147416uC(C147346u5 c147346u5) {
        String str = c147346u5.A05;
        String str2 = str;
        if (str != null) {
            this.A08 = str;
            ?? ValueOf = Integer.valueOf(c147346u5.A00);
            str2 = ValueOf;
            if (ValueOf != 0) {
                this.A03 = ValueOf.intValue();
                this.A06 = c147346u5.A03;
                ?? r0 = c147346u5.A01;
                str2 = r0;
                if (r0 != 0) {
                    this.A04 = r0;
                    this.A07 = c147346u5.A04;
                    ?? r02 = c147346u5.A02;
                    str2 = r02;
                    if (r02 != 0) {
                        this.A05 = r02;
                        this.A01 = null;
                        return;
                    }
                }
            }
        }
        Preconditions.checkNotNull(str2);
        throw C0RU.createAndThrow();
    }

    private void A00(C137236bs c137236bs) {
        if (this.A02) {
            return;
        }
        this.A00 = new C271918d(c137236bs.A00, 69088);
        this.A02 = true;
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A01;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSet2 = new HashSet(Arrays.asList(HotLikeSendEvent.class, DataSourceComposerEvent.class));
        this.A01 = hashSet2;
        return hashSet2;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "HotLikeShortcutPlugin";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b7  */
    /* JADX WARN: Type inference failed for: r6v2, types: [X.6FP, X.8s8] */
    /* JADX WARN: Type inference failed for: r6v3, types: [X.8s8] */
    /* JADX WARN: Type inference failed for: r6v4, types: [X.5Vz, X.8s8] */
    @Override // p000X.InterfaceC164527mK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) throws ExecutionException, InterruptedException, TimeoutException {
        C167787tA c167787tA;
        String strA01;
        ?? c6fp;
        C141366jS c141366jS;
        EnumC1283562n enumC1283562n;
        int iIntValue;
        if (!(composerEvent instanceof HotLikeSendEvent)) {
            if (composerEvent instanceof DataSourceComposerEvent) {
                Object obj = ((DataSourceComposerEvent) composerEvent).A00;
                if (obj instanceof C130886Ds) {
                    A00(c137236bs);
                    C130886Ds c130886Ds = (C130886Ds) obj;
                    Emoji emoji = this.A07;
                    Drawable drawable = this.A04;
                    C70C c70c = (C70C) interfaceC1518978u.AW9(C70C.class);
                    C24750yX.A0G(c137236bs, 0);
                    C24750yX.A0G(c130886Ds, 1);
                    C24750yX.A0G(drawable, 4);
                    C24750yX.A0G(c70c, 5);
                    String str = c130886Ds.A02;
                    if (str == null || str.length() == 0) {
                        c167787tA = new C167787tA(c70c);
                        c167787tA.A00 = drawable;
                        c167787tA.A01 = emoji;
                    } else {
                        InterfaceC77103i2 interfaceC77103i2 = (InterfaceC77103i2) C272118f.A01(66287);
                        BasicEmoji basicEmojiA03 = C2IP.A03((C2IP) interfaceC77103i2, str);
                        if (basicEmojiA03 == null) {
                            C18960nH.A0P("HotLikeShortcutPlugin", "Could not get emoji from customEmojilikeString: %s", str);
                            return;
                        }
                        Drawable drawableAlb = interfaceC77103i2.Alb(basicEmojiA03, c137236bs.A00.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190009));
                        c167787tA = new C167787tA(c70c);
                        c167787tA.A01 = basicEmojiA03;
                        c167787tA.A00 = drawableAlb;
                    }
                    interfaceC1518978u.Cvj(new C70C(c167787tA));
                    return;
                }
                return;
            }
            return;
        }
        A00(c137236bs);
        HotLikeSendEvent hotLikeSendEvent = (HotLikeSendEvent) composerEvent;
        C6DU c6du = (C6DU) this.A00.get();
        C113775Vj c113775Vj = this.A06;
        String str2 = this.A08;
        int i = this.A03;
        FbUserSession fbUserSession = this.A05;
        boolean zA0Q = C24750yX.A0Q(0, c137236bs, hotLikeSendEvent);
        C18O.A1M(c6du, 2, str2);
        C24750yX.A0G(fbUserSession, 6);
        String str3 = hotLikeSendEvent.A04;
        if (c113775Vj != null) {
            Sticker sticker = hotLikeSendEvent.A00;
            if (sticker != null && sticker.A01() == zA0Q) {
                if (i == zA0Q) {
                    i = 4;
                } else if (i == 13) {
                    i = 15;
                }
            }
            strA01 = c113775Vj.A01(i);
        } else {
            strA01 = null;
        }
        String str4 = null;
        if (str3 != null) {
            str4 = str3;
        }
        String str5 = hotLikeSendEvent.A02;
        String str6 = hotLikeSendEvent.A03;
        Sticker sticker2 = hotLikeSendEvent.A00;
        String str7 = hotLikeSendEvent.A05;
        int iA00 = 0;
        if (str5 != null) {
            c6fp = new C113905Vz();
            c6fp.A02 = str5;
            Integer num = hotLikeSendEvent.A01;
            if (num != C0RG.A00) {
                if (num == null || (iIntValue = num.intValue()) == zA0Q) {
                    enumC1283562n = EnumC1283562n.A04;
                    iA00 = c6du.A00(enumC1283562n);
                } else {
                    if (iIntValue == 3) {
                        enumC1283562n = EnumC1283562n.A02;
                    } else if (iIntValue == 2) {
                        enumC1283562n = EnumC1283562n.A03;
                    }
                    iA00 = c6du.A00(enumC1283562n);
                }
            }
            c6fp.A00 = iA00;
            c6fp.A03 = zA0Q;
        } else {
            if (str6 == null) {
                C18960nH.A0F("HotLikeShortcutPlugin", "Invalid parameters for sending hotlike");
                return;
            }
            c6fp = new C6FP();
            c6fp.A03 = str6;
            c6fp.A00 = sticker2;
            c6fp.A01(C159597e4.A00, new C9IU(C0RG.A00));
            if (str7 != null) {
                c6fp.A01(C159607e5.A00, new C9IR(str7));
            }
            if (sticker2 != null && sticker2.A01() == zA0Q) {
                C5WU c5wu = C5WU.A00;
                String str8 = sticker2.A0F;
                String str9 = sticker2.A0D;
                Integer numA00 = C7VH.A00(fbUserSession);
                AbstractC272018e.A05(68513);
                c6fp.A01(c5wu, new StickerPackMetadata(false, numA00, (!C157607aJ.A00(fbUserSession) || (c141366jS = ((AvatarConfigRepository) C1C7.A05(fbUserSession, 67685)).A00) == null) ? null : Long.valueOf(c141366jS.A02), str8, str9, null, false));
            }
        }
        c6fp.A0A = str3;
        c6fp.A09 = strA01;
        if (str4 != null) {
            AnonymousClass813 anonymousClass813 = new AnonymousClass813();
            anonymousClass813.A03("hotlike");
            anonymousClass813.A04(str2);
            new C29698Dwr(AwakeTimeSinceBootClock.INSTANCE.nowNanos(), 6).invoke(anonymousClass813);
            anonymousClass813.A00 = zA0Q ? 1 : 0;
            AbstractC93764aE.A10(c137236bs, anonymousClass813, str4);
        }
        AbstractC167517se.A02(c137236bs, new SendMessageEvent(c6fp, str2, null));
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z) {
            return;
        }
        A00(c137236bs);
    }
}

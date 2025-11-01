package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.SeekBar;
import androidx.lifecycle.Lifecycle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.attachments.VideoAttachmentData;
import com.facebook.messaging.attribution.InlineReplyFragment;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.attribution.ContentAppAttribution;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.messagelist.item.video.view.ThreadViewVideoAttachmentRichPlayer;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.user.model.UserKey;
import com.facebook.video.player.RichVideoPlayer;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;

/* renamed from: X.Ga9, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class ViewOnClickListenerC34479Ga9 implements View.OnClickListener {

    /* renamed from: $t */
    public final int f1780$t;
    public final Object A00;

    public ViewOnClickListenerC34479Ga9(Object obj, int i) {
        this.f1780$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:183:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d2  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) throws Resources.NotFoundException, NumberFormatException {
        int iA05;
        int i;
        String str;
        Message message;
        Message message2;
        C138216dd c138216dd;
        C51p c51p;
        Message message3;
        String str2;
        Message message4;
        String str3;
        C138246dg c138246dg;
        InterfaceC164857ms interfaceC164857ms;
        Message message5;
        int iA052;
        int i2;
        Message message6;
        Message message7;
        String str4;
        C0X0 c0x0;
        C137946dB c137946dB;
        C0X0 c0x02;
        InterfaceC164857ms interfaceC164857ms2;
        Message message8;
        Message message9;
        String str5;
        C186188pa c186188pa;
        switch (this.f1780$t) {
            case 0:
                iA052 = C0DX.A05(1808386425);
                G7a g7a = ((C7Lp) this.A00).A02;
                if (g7a != null) {
                    g7a.A00();
                }
                i2 = -1478275971;
                C0DX.A0B(i2, iA052);
                return;
            case 1:
                iA05 = C0DX.A05(780853196);
                G7a g7a2 = ((C7Lp) this.A00).A02;
                if (g7a2 != null) {
                    InlineReplyFragment inlineReplyFragment = g7a2.A00;
                    C1CI c1ci = inlineReplyFragment.A02;
                    if (c1ci == null) {
                        throw AnonymousClass001.A0O();
                    }
                    c1ci.A01();
                    C136156Zw c136156Zw = inlineReplyFragment.A04;
                    if (c136156Zw != null) {
                        MediaResource mediaResource = inlineReplyFragment.A09;
                        Intent intent = inlineReplyFragment.A00;
                        String str6 = inlineReplyFragment.A0D;
                        ThreadKey threadKey = inlineReplyFragment.A07;
                        ContentAppAttribution contentAppAttributionA02 = inlineReplyFragment.A05;
                        C136146Zv c136146Zv = c136156Zw.A00;
                        if (c136146Zv.A00 != null && mediaResource != null && (contentAppAttributionA02 != null || (str6 != null && intent != null))) {
                            if (contentAppAttributionA02 == null) {
                                FbUserSession fbUserSessionA03 = C1BN.A03();
                                GQ9 gq9 = (GQ9) C273418w.A0D(c136146Zv.A02);
                                if (intent == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                if (str6 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                contentAppAttributionA02 = gq9.A02(intent, fbUserSessionA03, str6);
                            }
                            InterfaceC36276HMc interfaceC36276HMc = c136146Zv.A00;
                            C24750yX.A0F(interfaceC36276HMc);
                            ImmutableList immutableListA0y = AbstractC93734aB.A0y(mediaResource);
                            if (contentAppAttributionA02 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            interfaceC36276HMc.CEy(contentAppAttributionA02, threadKey, immutableListA0y);
                        }
                    }
                    inlineReplyFragment.A10();
                    if (inlineReplyFragment.A0E) {
                        C136166Zx c136166Zx = inlineReplyFragment.A0K;
                        String str7 = inlineReplyFragment.A0C;
                        C1BN.A09();
                        C136166Zx.A00(c136166Zx, "send_inline_reply_dialog_event", str7);
                    }
                }
                i = -1721181360;
                C0DX.A0B(i, iA05);
                return;
            case 2:
                iA05 = C0DX.A05(84508616);
                G7a g7a3 = ((C7Lp) this.A00).A02;
                if (g7a3 != null) {
                    g7a3.A00();
                }
                i = 1125651402;
                C0DX.A0B(i, iA05);
                return;
            case 3:
                iA05 = C0DX.A05(-356661053);
                ((C136426aV) this.A00).AOh(null, C0RG.A01);
                i = 823933783;
                C0DX.A0B(i, iA05);
                return;
            case 4:
                iA05 = C0DX.A05(-1271660480);
                G50 g50 = (G50) this.A00;
                Message message10 = g50.A03;
                if (message10 != null) {
                    Fv6 fv6 = g50.A02;
                    ThreadKey threadKey2 = message10.A0V;
                    if (threadKey2 != null) {
                        C136426aV c136426aV = fv6.A00;
                        c136426aV.AOh(threadKey2.equals(c136426aV.A1X().A07) ? null : new C35107Gkh(c136426aV, threadKey2), C0RG.A0N);
                    }
                    G50.A00(g50);
                }
                i = 422413371;
                C0DX.A0B(i, iA05);
                return;
            case 5:
                iA05 = C0DX.A05(883540136);
                GJJ gjj = (GJJ) this.A00;
                FrameLayout frameLayout = gjj.A00;
                frameLayout.setVisibility(0);
                C43961wV c43961wV = gjj.A0E;
                if (c43961wV.A05()) {
                    c43961wV.A04();
                }
                if (gjj.A08 == null) {
                    int id = gjj.A00.getId();
                    C0X0 c0x03 = gjj.A01;
                    C136646ar c136646ar = (C136646ar) c0x03.A0X(id);
                    gjj.A08 = c136646ar;
                    if (c136646ar == null) {
                        C136646ar c136646ar2 = new C136646ar();
                        Bundle bundleA0G = C18N.A0G();
                        bundleA0G.putBoolean(AbstractC93724aA.A00(484), true);
                        c136646ar2.setArguments(bundleA0G);
                        gjj.A08 = c136646ar2;
                        C0A7 c0a7A0F = ECF.A0F(c0x03);
                        c0a7A0F.A0P(gjj.A08, id);
                        c0a7A0F.A06();
                    }
                    ((C6T5) gjj.A04.get()).A00 = gjj.A0C;
                    C136646ar c136646ar3 = gjj.A08;
                    Preconditions.checkNotNull(c136646ar3);
                    c136646ar3.A0G = gjj.A09;
                    if (gjj.A08 != null) {
                        UserKey userKeyA0R = ThreadKey.A0R(gjj.A0B.A0i);
                        if (userKeyA0R != null) {
                            C30299EHe c30299EHe = (C30299EHe) AbstractC272018e.A07(gjj.A0D.getContext(), 66697);
                            Lifecycle lifecycle = gjj.A08.getLifecycle();
                            C35070Gk2 c35070Gk2 = new C35070Gk2(gjj);
                            C24750yX.A0G(lifecycle, 1);
                            C35064Gjv c35064Gjv = new C35064Gjv(c35070Gk2, 0);
                            C34337GIt c34337GIt = C34337GIt.A05;
                            C24750yX.A0G(c34337GIt, 1);
                            AbstractC33075FjX.A00(lifecycle, c35064Gjv, c30299EHe.A01.ATs(c30299EHe.A00, c34337GIt, userKeyA0R));
                        } else {
                            GJJ.A01(gjj, null);
                        }
                    }
                }
                frameLayout.post(new HA5(gjj));
                i = -1803661768;
                C0DX.A0B(i, iA05);
                return;
            case 6:
                iA05 = C0DX.A05(2011990990);
                C138126dU c138126dU = (C138126dU) this.A00;
                CallerContext callerContext = C138126dU.A1h;
                SeekBar seekBar = c138126dU.A0E;
                if (seekBar != null) {
                    C138126dU.A0L(c138126dU, AnonymousClass001.A1N(seekBar.getVisibility()));
                }
                i = 499384429;
                C0DX.A0B(i, iA05);
                return;
            case 7:
                iA05 = C0DX.A05(961783512);
                C138126dU c138126dU2 = (C138126dU) this.A00;
                CallerContext callerContext2 = C138126dU.A1h;
                Message message11 = c138126dU2.A0Z;
                if (message11 != null && message11.A1q != null) {
                    ThreadViewVideoAttachmentRichPlayer threadViewVideoAttachmentRichPlayer = c138126dU2.A0o;
                    str = "threadViewRichPlayer";
                    if (threadViewVideoAttachmentRichPlayer != null) {
                        RichVideoPlayer richVideoPlayer = threadViewVideoAttachmentRichPlayer.A05;
                        if (richVideoPlayer.Bbl()) {
                            richVideoPlayer.Cgd(EnumC105054wK.A2g);
                            C138246dg c138246dg2 = c138126dU2.A0d;
                            if (c138246dg2 != null && (message2 = c138126dU2.A0Z) != null) {
                                String str8 = message2.A1q;
                                C24750yX.A0F(str8);
                                c138246dg2.A01.add(str8);
                                if (str8.equals(c138246dg2.A00)) {
                                    c138246dg2.A00 = null;
                                }
                            }
                            C138126dU.A0C(c138126dU2);
                        } else {
                            richVideoPlayer.A0N(EnumC105054wK.A2g, richVideoPlayer.Ahp());
                            C138246dg c138246dg3 = c138126dU2.A0d;
                            if (c138246dg3 != null && (message = c138126dU2.A0Z) != null) {
                                String str9 = message.A1q;
                                C24750yX.A0F(str9);
                                c138246dg3.A00 = str9;
                                c138246dg3.A01.remove(str9);
                            }
                            C138126dU.A0B(c138126dU2);
                        }
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                i = -870272742;
                C0DX.A0B(i, iA05);
                return;
            case 8:
                iA05 = C0DX.A05(919977977);
                C138126dU.A06((C138126dU) this.A00);
                i = 1270167284;
                C0DX.A0B(i, iA05);
                return;
            case 9:
                iA05 = C0DX.A05(-18794411);
                C138126dU c138126dU3 = (C138126dU) this.A00;
                CallerContext callerContext3 = C138126dU.A1h;
                if (c138126dU3.A1A || c138126dU3.A0Z == null) {
                    i = 1922578058;
                } else {
                    Context context = c138126dU3.getContext();
                    if (AnonymousClass039.A00(context, Activity.class) != null && (c138216dd = c138126dU3.A0e) != null) {
                        Message message12 = c138126dU3.A0Z;
                        C24750yX.A0F(message12);
                        if (C138216dd.A00(c138126dU3.A0S, message12)) {
                            if (c138216dd.A02()) {
                                Context contextA00 = AnonymousClass039.A00(context, Activity.class);
                                if (contextA00 != null && (c51p = c138126dU3.A0u) != null) {
                                    C51q c51qA00 = c51p.A00(contextA00);
                                    c51qA00.AHe(c138216dd.A01(contextA00), new FDQ(1, contextA00, c138126dU3, c51qA00), AbstractC105624xc.A00);
                                }
                            } else {
                                C133746Pz c133746Pz = c138126dU3.A0z;
                                if (c133746Pz != null) {
                                    AbstractC165617oR.A1T(c133746Pz, 2132029133);
                                }
                            }
                            i = 140610111;
                        }
                    }
                }
                C0DX.A0B(i, iA05);
                return;
            case 10:
                iA05 = C0DX.A05(-1172318464);
                C138126dU c138126dU4 = (C138126dU) this.A00;
                CallerContext callerContext4 = C138126dU.A1h;
                if (c138126dU4.A1A) {
                    i = 2081258347;
                } else {
                    if (C138126dU.A0Q(c138126dU4) && (message5 = c138126dU4.A0Z) != null) {
                        ThreadKey threadKey3 = message5.A0V;
                        if (threadKey3 == null) {
                            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
                            C0DX.A0B(51464900, iA05);
                            throw illegalStateExceptionA0O;
                        }
                        C273418w.A0G(c138126dU4.A1R);
                        C118315hS.A08(1, 143, threadKey3.A04);
                        C0X0 c0x04 = c138126dU4.A0H;
                        if (c0x04 != null) {
                            C273418w.A0G(c138126dU4.A1Q);
                            C181488gO c181488gO = c138126dU4.A0s;
                            C157627aL.A00(c0x04, threadKey3, c181488gO != null ? c181488gO.A04.A01("thread_entrypoint", "") : "");
                        }
                        i = 1023325538;
                    } else {
                        if (!C138126dU.A0R(c138126dU4)) {
                            Message message13 = c138126dU4.A0Z;
                            str = "threadViewRichPlayer";
                            if (message13 != null && message13.A09 == null) {
                                ThreadViewVideoAttachmentRichPlayer threadViewVideoAttachmentRichPlayer2 = c138126dU4.A0o;
                                if (threadViewVideoAttachmentRichPlayer2 != null) {
                                    RichVideoPlayer richVideoPlayer2 = threadViewVideoAttachmentRichPlayer2.A05;
                                    if (richVideoPlayer2.isPlaying()) {
                                        EnumC105054wK enumC105054wK = EnumC105054wK.A2g;
                                        richVideoPlayer2.Cgd(enumC105054wK);
                                        Message message14 = c138126dU4.A0Z;
                                        if (message14 != null && (interfaceC164857ms = c138126dU4.A0p) != null) {
                                            if (c138126dU4.A0I == null) {
                                                str = "fbUserSession";
                                            } else {
                                                interfaceC164857ms.C9Q(message14, richVideoPlayer2.Ahp());
                                            }
                                        }
                                        richVideoPlayer2.Cub(enumC105054wK, 0);
                                    } else {
                                        VideoAttachmentData videoAttachmentData = c138126dU4.A0S;
                                        if (videoAttachmentData != null && videoAttachmentData.A0R) {
                                            richVideoPlayer2.D1c(EnumC105054wK.A1R, false);
                                        }
                                        richVideoPlayer2.ChJ(EnumC105054wK.A2g);
                                        Message message15 = c138126dU4.A0Z;
                                        if (message15 != null && (str3 = message15.A1q) != null && (c138246dg = c138126dU4.A0d) != null) {
                                            c138246dg.A00 = str3;
                                            c138246dg.A01.remove(str3);
                                        }
                                    }
                                    i = -1429069387;
                                }
                                C24750yX.A0O(str);
                                throw C0RU.createAndThrow();
                            }
                            C138126dU.A0J(c138126dU4);
                            ThreadViewVideoAttachmentRichPlayer threadViewVideoAttachmentRichPlayer3 = c138126dU4.A0o;
                            if (threadViewVideoAttachmentRichPlayer3 != null) {
                                RichVideoPlayer richVideoPlayer3 = threadViewVideoAttachmentRichPlayer3.A05;
                                if (richVideoPlayer3.isPlaying()) {
                                    richVideoPlayer3.Cgd(EnumC105054wK.A2g);
                                } else {
                                    richVideoPlayer3.ChJ(EnumC105054wK.A2g);
                                    C138246dg c138246dg4 = c138126dU4.A0d;
                                    if (c138246dg4 != null && (message3 = c138126dU4.A0Z) != null && (str2 = message3.A1q) != null) {
                                        c138246dg4.A00 = str2;
                                        c138246dg4.A01.remove(str2);
                                    }
                                }
                                C138236df c138236df = c138126dU4.A0f;
                                if (c138236df != null && (message4 = c138126dU4.A0Z) != null) {
                                    c138236df.A02(EnumC125845w6.A04, null, message4);
                                    C6XU c6xu = c138126dU4.A0a;
                                    if (c6xu == null) {
                                        str = "chatEntityLogger";
                                    } else {
                                        String str10 = message4.A1f;
                                        ThreadKey threadKey4 = message4.A0V;
                                        ImmutableList immutableList = message4.A10;
                                        C24750yX.A0C(immutableList);
                                        Attachment attachment = (Attachment) AbstractC12100Xa.A0a(immutableList, 0);
                                        c6xu.A03(threadKey4, str10, attachment != null ? attachment.A0K : null);
                                    }
                                }
                                i = -1429069387;
                            }
                            C24750yX.A0O(str);
                            throw C0RU.createAndThrow();
                        }
                        i = 880744181;
                    }
                }
                C0DX.A0B(i, iA05);
                return;
            case 11:
                iA052 = C0DX.A05(-822784467);
                C138126dU c138126dU5 = (C138126dU) this.A00;
                CallerContext callerContext5 = C138126dU.A1h;
                if (c138126dU5.A1A) {
                    i2 = 1044641473;
                } else {
                    if (C138126dU.A0Q(c138126dU5) && (message8 = c138126dU5.A0Z) != null) {
                        ThreadKey threadKey5 = message8.A0V;
                        if (threadKey5 == null) {
                            IllegalStateException illegalStateExceptionA0O2 = AnonymousClass001.A0O();
                            C0DX.A0B(1259812308, iA052);
                            throw illegalStateExceptionA0O2;
                        }
                        C273418w.A0G(c138126dU5.A1R);
                        C118315hS.A08(1, 143, threadKey5.A04);
                        C0X0 c0x05 = c138126dU5.A0H;
                        if (c0x05 != null) {
                            C273418w.A0G(c138126dU5.A1Q);
                            C181488gO c181488gO2 = c138126dU5.A0s;
                            C157627aL.A00(c0x05, threadKey5, c181488gO2 != null ? c181488gO2.A04.A01("thread_entrypoint", "") : "");
                        }
                        i2 = -24492255;
                    } else {
                        if (!C138126dU.A0R(c138126dU5)) {
                            C273418w.A0G(c138126dU5.A1V);
                            str = "fbUserSession";
                            Message message16 = c138126dU5.A0Z;
                            String str11 = "threadViewRichPlayer";
                            if (message16 == null || c138126dU5.A0p == null || message16.A09 != null) {
                                C113475Ty c113475Ty = c138126dU5.A0v;
                                if (c113475Ty == null) {
                                    str11 = "fullScreenSpring";
                                } else {
                                    if (c113475Ty.A01 == 0.0d) {
                                        ThreadViewVideoAttachmentRichPlayer threadViewVideoAttachmentRichPlayer4 = c138126dU5.A0o;
                                        if (threadViewVideoAttachmentRichPlayer4 != null) {
                                            if (!threadViewVideoAttachmentRichPlayer4.A05.isPlaying() && (c0x0 = c138126dU5.A0H) != null && (c137946dB = c138126dU5.A15) != null) {
                                                Message message17 = c138126dU5.A0Z;
                                                c137946dB.A02(c0x0, c138126dU5.A1N, message17 != null ? message17.A0V : null, null, C18M.A00(51));
                                            }
                                            C138246dg c138246dg5 = c138126dU5.A0d;
                                            if (c138246dg5 != null && (message7 = c138126dU5.A0Z) != null && (str4 = message7.A1q) != null) {
                                                c138246dg5.A00 = str4;
                                                c138246dg5.A01.remove(str4);
                                            }
                                            c138126dU5.A17 = true;
                                            c138126dU5.A17 = false;
                                            C138126dU.A0A(c138126dU5);
                                        }
                                    } else {
                                        C138126dU.A04(c138126dU5);
                                    }
                                    C138236df c138236df2 = c138126dU5.A0f;
                                    if (c138236df2 != null && (message6 = c138126dU5.A0Z) != null) {
                                        c138236df2.A02(EnumC125845w6.A04, null, message6);
                                        C6XU c6xu2 = c138126dU5.A0a;
                                        if (c6xu2 == null) {
                                            str11 = "chatEntityLogger";
                                        } else {
                                            String str12 = message6.A1f;
                                            ThreadKey threadKey6 = message6.A0V;
                                            Attachment attachmentA0j = ECF.A0j(message6.A10, 0);
                                            c6xu2.A03(threadKey6, str12, attachmentA0j != null ? attachmentA0j.A0K : null);
                                        }
                                    }
                                    i2 = 2111380824;
                                }
                                C24750yX.A0O(str11);
                            } else {
                                ThreadViewVideoAttachmentRichPlayer threadViewVideoAttachmentRichPlayer5 = c138126dU5.A0o;
                                if (threadViewVideoAttachmentRichPlayer5 != null) {
                                    EnumC105054wK enumC105054wK2 = EnumC105054wK.A2g;
                                    RichVideoPlayer richVideoPlayer4 = threadViewVideoAttachmentRichPlayer5.A05;
                                    richVideoPlayer4.Cgd(enumC105054wK2);
                                    VideoAttachmentData videoAttachmentData2 = c138126dU5.A0S;
                                    int iAhp = (videoAttachmentData2 != null && videoAttachmentData2.A0R && richVideoPlayer4.BZT()) ? 0 : richVideoPlayer4.Ahp();
                                    Message message18 = c138126dU5.A0Z;
                                    if (message18 != null && (c0x02 = c138126dU5.A0H) != null && !c0x02.A1S() && (interfaceC164857ms2 = c138126dU5.A0p) != null) {
                                        if (c138126dU5.A0I != null) {
                                            interfaceC164857ms2.C9Q(message18, iAhp);
                                        }
                                        C24750yX.A0O(str);
                                    }
                                    richVideoPlayer4.Cub(enumC105054wK2, 0);
                                    i2 = 726219851;
                                }
                                C24750yX.A0O(str11);
                            }
                            throw C0RU.createAndThrow();
                        }
                        i2 = 1258392978;
                    }
                }
                C0DX.A0B(i2, iA052);
                return;
            default:
                iA052 = C0DX.A05(1039110809);
                C138126dU c138126dU6 = (C138126dU) this.A00;
                Integer numA01 = C138126dU.A01(c138126dU6);
                AbstractC152457Bd abstractC152457Bd = AbstractC152457Bd.$redex_init_class;
                int iIntValue = numA01.intValue();
                if (iIntValue == 1) {
                    c138126dU6.A1K.onClick(c138126dU6.A0y);
                    i2 = 1604403215;
                } else {
                    if (iIntValue == 2) {
                        InterfaceC164857ms interfaceC164857ms3 = c138126dU6.A0p;
                        if (interfaceC164857ms3 != null) {
                            interfaceC164857ms3.C4Q();
                        }
                        C138186da c138186da = c138126dU6.A0x;
                        if (c138186da != null) {
                            if (c138126dU6.A0I == null) {
                                C18N.A1A();
                                throw C0RU.createAndThrow();
                            }
                            Message message19 = c138126dU6.A0Z;
                            VideoAttachmentData videoAttachmentData3 = c138126dU6.A0S;
                            C2R7 c2r7A0H = ECF.A0H(C18M.A00(2080));
                            c2r7A0H.A0E("pigeon_reserved_keyword_module", "video_upload");
                            c2r7A0H.A0E("network", c138186da.A01.A0F());
                            if (message19 != null) {
                                c2r7A0H.A0A(message19.A0V, "thread_key");
                                c2r7A0H.A0E("message_id", message19.A1f);
                                c2r7A0H.A0E("offline_threading_id", message19.A1q);
                                c2r7A0H.A0A(message19.A04(), "message_type");
                            }
                            if (videoAttachmentData3 != null) {
                                c2r7A0H.A0A(videoAttachmentData3.A0H, Property.SYMBOL_Z_ORDER_SOURCE);
                                c2r7A0H.A0C("duration_ms", videoAttachmentData3.A04);
                                c2r7A0H.A0C("filesize", videoAttachmentData3.A06);
                            }
                            C35291fi c35291fi = c138186da.A00;
                            if (C30489EPu.A00 == null) {
                                synchronized (C30489EPu.class) {
                                    if (C30489EPu.A00 == null) {
                                        C30489EPu.A00 = new C30489EPu(c35291fi);
                                    }
                                }
                            }
                            C30489EPu.A00.A03(c2r7A0H);
                        }
                    } else if (iIntValue != 3) {
                        if (iIntValue == 5 && (message9 = c138126dU6.A0Z) != null && (str5 = message9.A1f) != null && (c186188pa = c138126dU6.A0M) != null) {
                            c186188pa.A01(c138126dU6.getContext(), new C34814Gfo(c138126dU6), str5).A00("video_placeholder_click");
                        }
                    }
                    i2 = 1604403215;
                }
                C0DX.A0B(i2, iA052);
                return;
        }
    }
}

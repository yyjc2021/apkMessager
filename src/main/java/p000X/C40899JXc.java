package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.connectionstatus.FbDataConnectionManager;
import com.facebook.common.util.StringLocaleUtil;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.media.viewer.fragment.mediaview.MediaViewFragment;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.photos.service.MediaMessageItem;
import com.facebook.messaging.photos.view.DefaultPhotoMessageItem;
import com.facebook.messaging.sharedimage.SharedMedia;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.widget.FbImageView;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.HashSet;
import java.util.concurrent.Executor;

/* renamed from: X.JXc */
/* loaded from: classes8.dex */
public final class C40899JXc {
    public final /* synthetic */ MediaViewFragment A00;

    public C40899JXc(MediaViewFragment mediaViewFragment) {
        this.A00 = mediaViewFragment;
    }

    /* JADX WARN: Removed duplicated region for block: B:337:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x00f1 A[PHI: r12
      0x00f1: PHI (r12v1 java.lang.String) = 
      (r12v0 java.lang.String)
      (r12v0 java.lang.String)
      (r12v0 java.lang.String)
      (r12v2 java.lang.String)
      (r12v4 java.lang.String)
      (r12v5 java.lang.String)
      (r12v6 java.lang.String)
     binds: [B:314:0x0009, B:318:0x0013, B:527:0x0396, B:593:0x04ad, B:474:0x02c1, B:379:0x00f9, B:375:0x00ef] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:391:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:434:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:451:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:487:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:493:0x0303 A[EDGE_INSN: B:615:0x0303->B:493:0x0303 BREAK  A[LOOP:1: B:519:0x0354->B:617:?]] */
    /* JADX WARN: Removed duplicated region for block: B:495:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:543:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:551:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:553:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:569:0x0456  */
    /* JADX WARN: Removed duplicated region for block: B:571:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:588:0x0499  */
    /* JADX WARN: Removed duplicated region for block: B:590:0x049d  */
    /* JADX WARN: Removed duplicated region for block: B:591:0x04a1  */
    /* JADX WARN: Removed duplicated region for block: B:599:0x04c2  */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00(int i) {
        boolean z;
        C40995JaQ c40995JaQ;
        String str;
        C40995JaQ c40995JaQ2;
        Executor executor;
        Message messageAzZ;
        String str2;
        String strAyR;
        ImmutableList immutableList;
        Message messageAzZ2;
        String strBDX;
        FbTextView fbTextView;
        Message messageAzZ3;
        MediaViewFragment mediaViewFragment = this.A00;
        InterfaceC44554Kya interfaceC44554Kya = mediaViewFragment.A0S;
        String strA00 = "galleryMediaModel";
        if (interfaceC44554Kya == null) {
            C24750yX.A0O(strA00);
        } else {
            if (interfaceC44554Kya.isEmpty()) {
                return;
            }
            InterfaceC44554Kya interfaceC44554Kya2 = mediaViewFragment.A0S;
            if (interfaceC44554Kya2 != null) {
                if (i >= interfaceC44554Kya2.AWC().size()) {
                    return;
                }
                if (mediaViewFragment.A0v) {
                    C18N.A1N(Integer.valueOf(mediaViewFragment.A02), mediaViewFragment.A1T, mediaViewFragment.A1R());
                    mediaViewFragment.A02 = i;
                }
                MediaMessageItem mediaMessageItem = (MediaMessageItem) MediaViewFragment.A08(mediaViewFragment).get(i);
                mediaViewFragment.A0e = mediaMessageItem;
                C27638Cz5 c27638Cz5 = mediaViewFragment.A0M;
                if (c27638Cz5 != null) {
                    c27638Cz5.A0F = mediaMessageItem;
                    if (mediaMessageItem == null || (messageAzZ3 = mediaMessageItem.AzZ()) == null || !messageAzZ3.A27) {
                        View view = c27638Cz5.A02;
                        if (view.getVisibility() == 8) {
                            view.setVisibility(0);
                        }
                        if (mediaMessageItem == null) {
                            strBDX = "";
                            String strA002 = StringLocaleUtil.A00(c27638Cz5.A0K, strBDX);
                            fbTextView = c27638Cz5.A0H;
                            if (fbTextView != null) {
                                fbTextView.setText(strA002);
                            }
                        }
                    } else {
                        View view2 = c27638Cz5.A02;
                        if (view2.getVisibility() == 0) {
                            view2.setVisibility(8);
                        }
                    }
                    strBDX = mediaMessageItem.BDX();
                    if (strBDX == null) {
                    }
                    String strA0022 = StringLocaleUtil.A00(c27638Cz5.A0K, strBDX);
                    fbTextView = c27638Cz5.A0H;
                    if (fbTextView != null) {
                    }
                }
                C24750yX.A0F(mediaMessageItem);
                C02P c02p = mediaViewFragment.A0C;
                if (c02p == null) {
                    str = "product";
                } else {
                    boolean z2 = false;
                    if (c02p != C02P.A0j) {
                        boolean zA1W = C18O.A1W(mediaMessageItem.Ayd().A0R, C5VO.A0I);
                        Message messageAzZ4 = mediaMessageItem.AzZ();
                        boolean z3 = true;
                        if (messageAzZ4 == null || !(mediaMessageItem instanceof DefaultPhotoMessageItem)) {
                            if (!(mediaMessageItem instanceof SharedMedia) || !((SharedMedia) mediaMessageItem).A03.A03()) {
                                z3 = false;
                            }
                            if (!zA1W && !z3) {
                                z2 = true;
                            }
                        } else {
                            String str3 = ((DefaultPhotoMessageItem) mediaMessageItem).A00.A0C;
                            if (str3 != null) {
                                C4GG c4ggA0e = C18N.A0e(messageAzZ4.A10);
                                while (c4ggA0e.hasNext()) {
                                    Attachment attachment = (Attachment) c4ggA0e.next();
                                    if (C24750yX.areEqual(str3, attachment.A0H) && C82903su.A00(attachment)) {
                                        break;
                                    }
                                }
                                z3 = false;
                                if (!zA1W) {
                                    z2 = true;
                                }
                            }
                        }
                    }
                    ThreadSummary threadSummary = mediaViewFragment.A0Y;
                    Capabilities capabilities = threadSummary != null ? threadSummary.A13 : null;
                    C41971Jsi c41971Jsi = mediaViewFragment.A0T;
                    if (c41971Jsi == null) {
                        strA00 = "mediaViewOverlayController";
                    } else {
                        C40995JaQ c40995JaQ3 = mediaViewFragment.A0I;
                        if (c40995JaQ3 == null) {
                            strA00 = "mediaViewPagerController";
                        } else {
                            View viewA01 = c40995JaQ3.A01(i);
                            if (viewA01 instanceof C39238IkA) {
                                FbImageView fbImageView = ((C39238IkA) viewA01).A0R;
                                z = false;
                                if (fbImageView != null && fbImageView.getVisibility() == 0) {
                                    z = true;
                                }
                            } else {
                                z = false;
                            }
                            C24750yX.A0G(mediaMessageItem, 1);
                            if (z2) {
                                boolean z4 = C41971Jsi.A01(c41971Jsi);
                                c41971Jsi.A0u = z4;
                                C40238J6b c40238J6b = c41971Jsi.A0b;
                                if (c40238J6b != null) {
                                    C41971Jsi.A03(c41971Jsi, mediaMessageItem, capabilities);
                                    c40238J6b.A01.setVisibility(8);
                                    if (c41971Jsi.A0x || (messageAzZ2 = mediaMessageItem.AzZ()) == null || !messageAzZ2.A29) {
                                        if (z) {
                                            c41971Jsi.A03.setVisibility(8);
                                        } else {
                                            c41971Jsi.A03.setVisibility(0);
                                        }
                                        if (c41971Jsi.A0o == null) {
                                            C41971Jsi.A00(c41971Jsi);
                                        }
                                    } else {
                                        c41971Jsi.A03.setVisibility(8);
                                    }
                                }
                                C40263J7e c40263J7e = c41971Jsi.A0k;
                                if (c40263J7e != null) {
                                    c40263J7e.A03.setVisibility(0);
                                }
                                J58 j58 = c41971Jsi.A0d;
                                if (j58 != null) {
                                    j58.A00.setVisibility(8);
                                    j58.A01.setVisibility(8);
                                }
                                J57 j57 = c41971Jsi.A0a;
                                if (j57 != null) {
                                    j57.A03.setVisibility(8);
                                    j57.A01.setVisibility(8);
                                }
                                J59 j59 = c41971Jsi.A0n;
                                if (j59 != null) {
                                    j59.A01.setVisibility(8);
                                }
                                if (mediaMessageItem.BXn()) {
                                    boolean z5 = AbstractC41818JoB.A00(c41971Jsi.A0G, mediaMessageItem) ? false : true;
                                    FbUserSession fbUserSession = c41971Jsi.A0G;
                                    boolean z6 = !AbstractC41818JoB.A00(fbUserSession, mediaMessageItem);
                                    InterfaceC44575Kyv interfaceC44575Kyv = c41971Jsi.A0i;
                                    if (interfaceC44575Kyv != null) {
                                        interfaceC44575Kyv.CEG(Boolean.valueOf(C18O.A1W(c41971Jsi.A0s, C0RG.A0j)), i, c41971Jsi.A0u, z5, z6, C41971Jsi.A03(c41971Jsi, mediaMessageItem, capabilities), C41971Jsi.A02(c41971Jsi, mediaMessageItem));
                                    }
                                    InterfaceC44575Kyv interfaceC44575Kyv2 = c41971Jsi.A0h;
                                    if (interfaceC44575Kyv2 != null) {
                                        interfaceC44575Kyv2.CEG(Boolean.valueOf(C18O.A1W(c41971Jsi.A0s, C0RG.A0j)), i, c41971Jsi.A0u, z5, z6, C41971Jsi.A03(c41971Jsi, mediaMessageItem, capabilities), C41971Jsi.A02(c41971Jsi, mediaMessageItem));
                                    }
                                    if (C41971Jsi.A02(c41971Jsi, mediaMessageItem)) {
                                        AbstractC22360AkL.A1B(c41971Jsi.A0P, fbUserSession);
                                        boolean z7 = C18N.A1X(C1CO.A08(), 36320811847074682L);
                                        c41971Jsi.A0w = z7;
                                        C40235J5y c40235J5y = c41971Jsi.A0m;
                                        if (c40235J5y != null) {
                                            boolean z8 = c41971Jsi.A0u;
                                            if (!z7) {
                                                boolean z9 = z8;
                                                c40235J5y.A01.setVisibility(z9 ? 0 : 8);
                                            }
                                        }
                                        ?? r9 = 0;
                                        r9 = 0;
                                        r9 = 0;
                                        if (c41971Jsi.A0s != C0RG.A15) {
                                            boolean zA1S = AnonymousClass001.A1S(mediaMessageItem.Ayd().A0T);
                                            FbUserSession fbUserSession2 = c41971Jsi.A0G;
                                            ThreadKey threadKey = c41971Jsi.A0q;
                                            C24750yX.A0G(fbUserSession2, 0);
                                            C24750yX.A0G(threadKey, 1);
                                            if (ThreadKey.A0r(threadKey) && mediaMessageItem.BV8()) {
                                                String str4 = mediaMessageItem.Ayd().A0y;
                                                if ((!C24750yX.areEqual(str4, "image/gif") && !C24750yX.areEqual(str4, "image/webp")) || C18N.A1X(C1CO.A08(), 36323345876209834L)) {
                                                }
                                            } else if (!zA1S) {
                                                r9 = 1;
                                            }
                                        }
                                        c41971Jsi.A0v = r9;
                                        C40236J5z c40236J5z = c41971Jsi.A0o;
                                        if (c40236J5z != null) {
                                            c40236J5z.A01.setVisibility(AbstractC165627oS.A01(r9));
                                        }
                                        J6I j6i = c41971Jsi.A0e;
                                        if (j6i != null) {
                                            C41971Jsi.A03(c41971Jsi, mediaMessageItem, capabilities);
                                            boolean zA02 = C41971Jsi.A02(c41971Jsi, mediaMessageItem);
                                            C24750yX.A0G(fbUserSession, 0);
                                            if (zA02 && C18N.A1X(C273418w.A09(j6i.A02), 36320811847074682L)) {
                                                j6i.A01.setVisibility(0);
                                                ((C22470AmA) C273418w.A0D(j6i.A03)).A0B(j6i.A06, "MEDIA_VIEWER");
                                            } else {
                                                j6i.A01.setVisibility(8);
                                            }
                                        }
                                        if (z && AbstractC41818JoB.A02(fbUserSession, mediaMessageItem)) {
                                            c41971Jsi.A03.setVisibility(0);
                                            C40235J5y c40235J5y2 = c41971Jsi.A0m;
                                            if (c40235J5y2 != null) {
                                                c40235J5y2.A01.setVisibility(8);
                                            }
                                            C40236J5z c40236J5z2 = c41971Jsi.A0o;
                                            if (c40236J5z2 != null) {
                                                c40236J5z2.A01.setVisibility(8);
                                            }
                                        }
                                        Integer num = C0RG.A00;
                                        Integer num2 = mediaViewFragment.A0j;
                                        if (num2 == null) {
                                            strA00 = AbstractC93724aA.A00(91);
                                        } else if (num != num2) {
                                            int i2 = i + 4;
                                            InterfaceC44554Kya interfaceC44554Kya3 = mediaViewFragment.A0S;
                                            if (interfaceC44554Kya3 != null) {
                                                if (i2 >= interfaceC44554Kya3.AWC().size()) {
                                                }
                                            }
                                        } else if (i < 4) {
                                            C1738389u c1738389u = mediaViewFragment.A0R;
                                            str = "sharedMediaLoader";
                                            if (c1738389u != null) {
                                                ThreadKey threadKey2 = c1738389u.A07;
                                                if ((threadKey2 == null || !threadKey2.A15()) && c1738389u.A0D != null) {
                                                    Context context = mediaViewFragment.getContext();
                                                    if (context == null) {
                                                        context = FbInjector.A00();
                                                    }
                                                    AbstractC93754aD.A1J(context);
                                                    ThreadKey threadKey3 = c1738389u.A07;
                                                    if (threadKey3 != null) {
                                                        C1738489v c1738489v = c1738389u.A08;
                                                        if (C24750yX.areEqual(c1738489v.A01, threadKey3) && !c1738389u.A0E) {
                                                            c1738389u.A0E = true;
                                                            if (!threadKey3.A15() && (immutableList = c1738489v.A02) != null) {
                                                                C4GG c4ggA0e2 = C18N.A0e(immutableList);
                                                                while (true) {
                                                                    if (!c4ggA0e2.hasNext()) {
                                                                        break;
                                                                    }
                                                                    String strA02 = ((MediaMessageItem) c4ggA0e2.next()).Ayd().A02();
                                                                    if (strA02 != null) {
                                                                        ThreadKey threadKey4 = c1738389u.A07;
                                                                        if (threadKey4 != null) {
                                                                            C1738589w c1738589w = c1738389u.A09;
                                                                            FbUserSession fbUserSession3 = c1738389u.A00;
                                                                            C1738889z c1738889z = c1738389u.A06;
                                                                            Preconditions.checkNotNull(c1738889z);
                                                                            c1738589w.A03 = c1738889z;
                                                                            c1738589w.A05.A08(new C9CM(threadKey4, c1738589w), threadKey4.A0z(), new HGN(context, fbUserSession3, threadKey4, c1738589w, strA02, 1));
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                c40995JaQ = mediaViewFragment.A0I;
                                                str = "mediaViewPagerController";
                                                if (c40995JaQ == null) {
                                                    MediaMessageItem mediaMessageItemA03 = c40995JaQ.A03();
                                                    if (!mediaViewFragment.A0u || mediaMessageItemA03 == null || (strAyR = mediaMessageItemA03.AyR()) == null) {
                                                        mediaViewFragment.A0u = false;
                                                        if (mediaViewFragment.A0v) {
                                                            C40995JaQ c40995JaQ4 = mediaViewFragment.A0I;
                                                            if (c40995JaQ4 != null) {
                                                                MediaMessageItem mediaMessageItemA032 = c40995JaQ4.A03();
                                                                if (mediaMessageItemA032 != null && mediaMessageItemA032.AyR() != null) {
                                                                    Number number = (Number) AbstractC93744aC.A0h(mediaViewFragment.A1T, i);
                                                                    int iIntValue = number != null ? number.intValue() : mediaViewFragment.A01;
                                                                    C40995JaQ c40995JaQ5 = mediaViewFragment.A0I;
                                                                    if (c40995JaQ5 != null) {
                                                                        int iA0I = c40995JaQ5.A03.A0I();
                                                                        ImmutableList immutableListA00 = C40995JaQ.A00(c40995JaQ5);
                                                                        if (iA0I < immutableListA00.size() && ((MediaMessageItem) immutableListA00.get(iA0I)).Ayd().A0R == C5VO.A0I) {
                                                                            C37629Hu2 c37629Hu2 = c40995JaQ5.A09;
                                                                            c37629Hu2.A05 = null;
                                                                            c37629Hu2.A0K(iIntValue);
                                                                        }
                                                                        c40995JaQ2 = mediaViewFragment.A0I;
                                                                        if (c40995JaQ2 != null) {
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            c40995JaQ2 = mediaViewFragment.A0I;
                                                            if (c40995JaQ2 != null) {
                                                                MediaMessageItem mediaMessageItemA033 = c40995JaQ2.A03();
                                                                if (mediaMessageItemA033 == null || (messageAzZ = mediaMessageItemA033.AzZ()) == null || (str2 = messageAzZ.A1f) == null || !C2A7.A0Q(messageAzZ)) {
                                                                    executor = mediaViewFragment.A0m;
                                                                    if (executor != null) {
                                                                        str = "nonUiExecutorService";
                                                                    } else {
                                                                        executor.execute(new RunnableC42927KRf(mediaViewFragment));
                                                                        if (mediaViewFragment.A0A != null) {
                                                                            if (C18N.A1X(C1CO.A08(), 36321254229755305L)) {
                                                                                ImmutableList immutableListA08 = MediaViewFragment.A08(mediaViewFragment);
                                                                                int i3 = i + 1;
                                                                                if (i3 < immutableListA08.size()) {
                                                                                    MediaViewFragment.A0A(((MediaMessageItem) immutableListA08.get(i3)).AsZ(), mediaViewFragment);
                                                                                }
                                                                                int i4 = i - 1;
                                                                                if (i4 >= 0) {
                                                                                    MediaViewFragment.A0A(((MediaMessageItem) immutableListA08.get(i4)).AsZ(), mediaViewFragment);
                                                                                    return;
                                                                                }
                                                                                return;
                                                                            }
                                                                            return;
                                                                        }
                                                                        strA00 = "fbUserSession";
                                                                    }
                                                                } else {
                                                                    HashSet hashSet = mediaViewFragment.A1S;
                                                                    if (!hashSet.contains(str2) && !C2A7.A0R(messageAzZ)) {
                                                                        C138226de c138226de = (C138226de) C273418w.A0D(mediaViewFragment.A15);
                                                                        FbUserSession fbUserSession4 = mediaViewFragment.A0A;
                                                                        if (fbUserSession4 == null) {
                                                                            str = "fbUserSession";
                                                                        } else {
                                                                            C138226de.A00(fbUserSession4, c138226de, str2, "SEEN");
                                                                            hashSet.add(str2);
                                                                            executor = mediaViewFragment.A0m;
                                                                            if (executor != null) {
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        MediaMessageItem mediaMessageItem2 = mediaViewFragment.A0d;
                                                        if (mediaMessageItem2 == null) {
                                                            str = "initialMediaItem";
                                                        } else {
                                                            String strAyR2 = mediaMessageItem2.AyR();
                                                            if (strAyR2 != null) {
                                                                ThreadKey threadKey5 = mediaViewFragment.A0X;
                                                                if (threadKey5 == null) {
                                                                    C24750yX.A0O("threadKey");
                                                                } else if (threadKey5.A15()) {
                                                                    if (mediaMessageItemA03.AzM() != null) {
                                                                        strAyR = mediaMessageItemA03.AzM();
                                                                        strAyR2 = mediaMessageItem2.AzM();
                                                                        if (AbstractC18140lj.A0c(strAyR, strAyR2, true)) {
                                                                        }
                                                                    }
                                                                    mediaViewFragment.A0u = false;
                                                                    if (mediaViewFragment.A0v) {
                                                                    }
                                                                } else if (AbstractC18140lj.A0c(strAyR, strAyR2, true)) {
                                                                    C40995JaQ c40995JaQ6 = mediaViewFragment.A0I;
                                                                    if (c40995JaQ6 != null) {
                                                                        int iA0I2 = c40995JaQ6.A03.A0I();
                                                                        int i5 = mediaViewFragment.A01;
                                                                        C37629Hu2 c37629Hu22 = c40995JaQ6.A09;
                                                                        c37629Hu22.A0F = Integer.valueOf(c40995JaQ6.A00);
                                                                        ImmutableList immutableListA002 = C40995JaQ.A00(c40995JaQ6);
                                                                        if (iA0I2 < immutableListA002.size() && ((MediaMessageItem) immutableListA002.get(iA0I2)).Ayd().A0R == C5VO.A0I) {
                                                                            c37629Hu22.A0K(i5);
                                                                        }
                                                                        MediaViewFragment.A0G(mediaViewFragment);
                                                                        mediaViewFragment.A0u = false;
                                                                        if (mediaViewFragment.A0v) {
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            c40995JaQ = mediaViewFragment.A0I;
                                            str = "mediaViewPagerController";
                                            if (c40995JaQ == null) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    C24750yX.A0O(strA00);
                }
                C24750yX.A0O(str);
            }
        }
        throw C0RU.createAndThrow();
    }

    public void A01(J0L j0l) {
        boolean z;
        String str;
        MediaViewFragment mediaViewFragment = this.A00;
        String strName = ((FbDataConnectionManager) C273418w.A0D(mediaViewFragment.A17)).A04().name();
        C41853JqY c41853JqY = mediaViewFragment.A0K;
        if (c41853JqY == null) {
            str = "mediaViewerLogger";
        } else {
            ThreadKey threadKey = mediaViewFragment.A0X;
            if (threadKey != null) {
                MediaMessageItem mediaMessageItem = mediaViewFragment.A0e;
                Message messageAzZ = mediaMessageItem != null ? mediaMessageItem.AzZ() : null;
                String strA02 = null;
                String strA03 = null;
                C24750yX.A0G(strName, 0);
                if (!(j0l instanceof C38775IYn)) {
                    throw C18N.A16();
                }
                if (messageAzZ == null || !(AbstractC182408iA.A05(messageAzZ) || C118395hd.A02(messageAzZ))) {
                    z = false;
                } else {
                    strA03 = AbstractC182408iA.A03(messageAzZ);
                    strA02 = AbstractC182408iA.A02(messageAzZ);
                    z = true;
                }
                C38775IYn c38775IYn = (C38775IYn) j0l;
                if (!c38775IYn.A01) {
                    String str2 = c38775IYn.A00;
                    C41853JqY.A02(c41853JqY, null, "PHOTO");
                    C62112rg c62112rgA0A = C18O.A0A(c41853JqY.A00, C18M.A00(2050));
                    if (c62112rgA0A.isSampled()) {
                        c62112rgA0A.A7f("error_message", str2);
                        c62112rgA0A.A6X(TraceFieldType.ErrorCode, null);
                        c62112rgA0A.A7f("connection_quality", strName);
                        c62112rgA0A.A5q(null, "source_click_category");
                        AbstractC93734aB.A1M(c62112rgA0A, c41853JqY.A01);
                        c62112rgA0A.A7f("media_type", "PHOTO");
                        c62112rgA0A.A6X("position", null);
                        c62112rgA0A.A6X(TraceFieldType.Duration, null);
                        c62112rgA0A.Beo();
                        return;
                    }
                    return;
                }
                C41853JqY.A02(c41853JqY, null, "PHOTO");
                C56332fO c56332fO = new C56332fO(C18O.A0A(c41853JqY.A00, "received_visual_open"), 200);
                if (C0JZ.A00(c56332fO)) {
                    c56332fO.A0C("error_message", null);
                    c56332fO.A0B(TraceFieldType.ErrorCode, null);
                    c56332fO.A0C("connection_quality", strName);
                    c56332fO.A08(null, "source_click_category");
                    c56332fO.A0C("entry_point", c41853JqY.A01);
                    c56332fO.A0C("media_type", "PHOTO");
                    c56332fO.A0B("position", null);
                    c56332fO.A0B(TraceFieldType.Duration, null);
                    c56332fO.A08(AbstractC77253iK.A00(threadKey), "thread_type");
                    c56332fO.A0C(AbstractC44809L6o.A00(2), z ? strA03 : null);
                    c56332fO.A0C("creation_interface", z ? strA02 : null);
                    c56332fO.Beo();
                    return;
                }
                return;
            }
            str = "threadKey";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}

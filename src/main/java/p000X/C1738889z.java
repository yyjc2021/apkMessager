package p000X;

import android.net.Uri;
import androidx.viewpager.widget.ViewPager;
import com.facebook.messaging.media.viewer.adapter.MediaViewPager;
import com.facebook.messaging.media.viewer.fragment.mediaview.MediaViewFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.photos.service.MediaMessageItem;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.89z */
/* loaded from: classes5.dex */
public final class C1738889z implements InterfaceC22113Afv {
    public final /* synthetic */ C1738389u A00;

    public C1738889z(C1738389u c1738389u) {
        this.A00 = c1738389u;
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x01c5  */
    @Override // p000X.InterfaceC22113Afv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void ATW(C209129wr c209129wr) {
        boolean z;
        MediaViewPager mediaViewPager;
        Iterator<E> it;
        Uri uri;
        C1738389u c1738389u = this.A00;
        ThreadKey threadKey = c1738389u.A07;
        C1738489v c1738489v = c1738389u.A08;
        if (C24750yX.areEqual(threadKey, c1738489v.A01)) {
            c1738389u.A0E = false;
            if (c209129wr != null) {
                C209129wr c209129wrA00 = c209129wr.A00(C5VO.A04);
                c1738389u.A0D = c209129wrA00.A04 ? c209129wrA00.A02 : null;
                ImmutableList immutableList = c209129wrA00.A01;
                C24750yX.A0B(immutableList);
                ImmutableList immutableListReverse = AbstractC202779jZ.A00(immutableList).reverse();
                C24750yX.A0F(immutableListReverse);
                Iterator<E> it2 = immutableListReverse.iterator();
                while (it2.hasNext()) {
                    c1738489v.A04((MediaMessageItem) it2.next());
                }
            }
            C205759pT c205759pT = c1738389u.A05;
            if (c205759pT != null) {
                MediaViewFragment mediaViewFragment = c205759pT.A00;
                ThreadKey threadKey2 = mediaViewFragment.A0X;
                if (threadKey2 == null) {
                    C24750yX.A0O("threadKey");
                } else if (!threadKey2.A15()) {
                    C41201r9 c41201r9 = (C41201r9) C273418w.A0D(mediaViewFragment.A1I);
                    ThreadKey threadKey3 = mediaViewFragment.A0X;
                    if (threadKey3 != null) {
                        if (c41201r9.A07(threadKey3)) {
                            z = true;
                            String strA00 = "mediaViewPagerController";
                            if (z) {
                                Integer num = mediaViewFragment.A0j;
                                if (num == null) {
                                    strA00 = AbstractC93724aA.A00(91);
                                } else if (num != C0RG.A01) {
                                    C1738489v c1738489v2 = mediaViewFragment.A0b;
                                    if (c1738489v2 == null) {
                                        strA00 = "mediaMessageDataCache";
                                    } else {
                                        ThreadKey threadKey4 = mediaViewFragment.A0X;
                                        if (threadKey4 != null) {
                                            c1738489v2.A02(threadKey4);
                                            C40995JaQ c40995JaQ = mediaViewFragment.A0I;
                                            if (c40995JaQ != null) {
                                                MediaMessageItem mediaMessageItem = mediaViewFragment.A0e;
                                                ImmutableList immutableListA00 = C40995JaQ.A00(c40995JaQ);
                                                C37629Hu2 c37629Hu2 = c40995JaQ.A09;
                                                c37629Hu2.A0E = immutableListA00;
                                                c37629Hu2.A06();
                                                if (mediaMessageItem != null) {
                                                    int size = immutableListA00.size();
                                                    int i = 0;
                                                    while (i < size) {
                                                        String strAyR = mediaMessageItem.AyR();
                                                        if ((strAyR != null && strAyR.equalsIgnoreCase(((MediaMessageItem) immutableListA00.get(i)).AyR())) || ((uri = mediaMessageItem.Ayd().A0G) != null && uri.equals(((MediaMessageItem) immutableListA00.get(i)).Ayd().A0G))) {
                                                            break;
                                                        } else {
                                                            i++;
                                                        }
                                                    }
                                                    i = 0;
                                                    c40995JaQ.A07(i);
                                                    if (!immutableListA00.isEmpty() && c40995JaQ.A0D.A15()) {
                                                        int iA08 = C18N.A08(C1CO.A03(), 72622554037617753L);
                                                        ViewPager viewPager = c40995JaQ.A03;
                                                        int iA0I = viewPager.A0I() - iA08;
                                                        int iA0I2 = viewPager.A0I() + iA08;
                                                        it = immutableListA00.iterator();
                                                        int i2 = 0;
                                                        while (it.hasNext()) {
                                                            int i3 = i2 + 1;
                                                            MediaMessageItem mediaMessageItem2 = (MediaMessageItem) it.next();
                                                            if (mediaMessageItem2.Ayd().A0R == C5VO.A0I && C18N.A1X(C1CO.A03(), 72341079059732965L) && (iA08 <= 0 || (i2 >= iA0I && i2 <= iA0I2))) {
                                                                String strA0k = C18O.A0k(C1CO.A03(), 72904029013475665L);
                                                                MediaResource mediaResourceAyd = mediaMessageItem2.Ayd();
                                                                String strA02 = mediaResourceAyd.A02();
                                                                String strA03 = C24750yX.A03(mediaResourceAyd.A0G);
                                                                if (strA02 != null && !AbstractC202589jF.A00(strA0k)) {
                                                                    ((C189208vl) C272118f.A01(69570)).A02(PlayerOrigin.A0S, EnumC51004OiO.A0R, C88d.A0B, EnumC189278vs.A0m, strA02, strA03, "", "stax_thread_video_message_media_viewer_groot", false, true);
                                                                }
                                                            }
                                                            i2 = i3;
                                                        }
                                                    }
                                                    mediaViewPager = mediaViewFragment.A0H;
                                                    strA00 = "mediaViewPager";
                                                    if (mediaViewPager != null) {
                                                    }
                                                } else {
                                                    i = 0;
                                                    c40995JaQ.A07(i);
                                                    if (!immutableListA00.isEmpty()) {
                                                        int iA082 = C18N.A08(C1CO.A03(), 72622554037617753L);
                                                        ViewPager viewPager2 = c40995JaQ.A03;
                                                        int iA0I3 = viewPager2.A0I() - iA082;
                                                        int iA0I22 = viewPager2.A0I() + iA082;
                                                        it = immutableListA00.iterator();
                                                        int i22 = 0;
                                                        while (it.hasNext()) {
                                                        }
                                                    }
                                                    mediaViewPager = mediaViewFragment.A0H;
                                                    strA00 = "mediaViewPager";
                                                    if (mediaViewPager != null) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                C24750yX.A0O(strA00);
                            } else {
                                C40995JaQ c40995JaQ2 = mediaViewFragment.A0I;
                                if (c40995JaQ2 != null) {
                                    ImmutableList immutableListA002 = C40995JaQ.A00(c40995JaQ2);
                                    int iA0I4 = c40995JaQ2.A03.A0I();
                                    if (C0RG.A00 == c40995JaQ2.A0F) {
                                        iA0I4 += immutableListA002.size() - c40995JaQ2.A09.A0D();
                                    }
                                    C37629Hu2 c37629Hu22 = c40995JaQ2.A09;
                                    c37629Hu22.A0E = immutableListA002;
                                    c37629Hu22.A06();
                                    c40995JaQ2.A07(iA0I4);
                                    mediaViewPager = mediaViewFragment.A0H;
                                    strA00 = "mediaViewPager";
                                    if (mediaViewPager != null) {
                                        if (mediaViewPager.getTranslationY() != 0.0f) {
                                            MediaViewPager mediaViewPager2 = mediaViewFragment.A0H;
                                            if (mediaViewPager2 != null) {
                                                MediaViewFragment.A0B(mediaViewPager2, mediaViewFragment, 0, false);
                                            }
                                        }
                                        CAh cAh = (CAh) mediaViewFragment.A1U.getValue();
                                        ThreadKey threadKey5 = mediaViewFragment.A0X;
                                        if (threadKey5 != null) {
                                            ArrayList arrayListA0v = AnonymousClass001.A0v(MediaViewFragment.A08(mediaViewFragment));
                                            cAh.A00 = threadKey5;
                                            cAh.A01 = arrayListA0v;
                                            return;
                                        }
                                    }
                                }
                                C24750yX.A0O(strA00);
                            }
                        } else {
                            ThreadKey threadKey6 = mediaViewFragment.A0X;
                            if (threadKey6 != null) {
                                boolean zA16 = threadKey6.A16();
                                z = false;
                                if (zA16) {
                                }
                                String strA002 = "mediaViewPagerController";
                                if (z) {
                                }
                            }
                        }
                    }
                    C24750yX.A0O("threadKey");
                }
                throw C0RU.createAndThrow();
            }
        }
    }

    @Override // p000X.InterfaceC22113Afv
    public void ATZ(Throwable th) {
        C24750yX.A0G(th, 0);
        C1738389u c1738389u = this.A00;
        C18960nH.A0H("SharedMediaLoader", "fetching thread media history failed", th);
        c1738389u.A0E = false;
    }
}

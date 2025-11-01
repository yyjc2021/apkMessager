package com.facebook.video.plugins;

import android.content.Context;
import android.util.AttributeSet;
import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165647oU;
import p000X.AbstractC22355AkG;
import p000X.AbstractC272018e;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36440HSv;
import p000X.AbstractC36482HUz;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C02M;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C2D2;
import p000X.C40688JOf;
import p000X.C42015Jtq;
import p000X.C4KU;
import p000X.C5LB;
import p000X.C6J9;
import p000X.ECK;
import p000X.HTL;
import p000X.I7B;
import p000X.K4V;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class SeekBarPreviewThumbnailPlugin extends AbstractC36482HUz {
    public C42015Jtq A00;
    public SeekBarPreviewThumbnailView A01;
    public final C40688JOf A02;
    public final HTL A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeekBarPreviewThumbnailPlugin(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A03 = AbstractC22355AkG.A0H(432);
        this.A02 = (C40688JOf) C272118f.A01(115002);
    }

    @Override // p000X.AbstractC36482HUz
    public void A0N() {
        int i;
        C02M.A05("SeekBarPreviewThumbnailPlugin.onUnload", 1984002381);
        try {
            C42015Jtq c42015Jtq = this.A00;
            if (c42015Jtq != null) {
                C02M.A05("ScrubberPreviewThumbnailController.cleanup", -517904300);
                try {
                    C42015Jtq.A04(c42015Jtq);
                    c42015Jtq.A0A.A06(AbstractC10760Rg.A0Z("thumbnail_sprite_uri_fetch_info_fetch_", c42015Jtq.A0E));
                    C02M.A05("ScrubberPreviewThumbnailController.cancelAllPendingThumbnailImageLoadFetch", 460572575);
                    try {
                        I7B i7b = c42015Jtq.A0D;
                        if (i7b != null) {
                            int size = AbstractC93764aE.A0R(i7b, 248549825).size();
                            for (int i2 = 0; i2 < size; i2++) {
                                C5LB c5lb = c42015Jtq.A0A;
                                StringBuilder sbA0k = AnonymousClass001.A0k();
                                sbA0k.append("thumbnail_sprite_uri_fetch_sprite_download_");
                                AbstractC36440HSv.A1D(sbA0k, i2);
                                c5lb.A06(AnonymousClass001.A0e(c42015Jtq.A0E, sbA0k));
                            }
                        }
                        C02M.A00(-1295789560);
                        c42015Jtq.A0H = false;
                        c42015Jtq.A0D = null;
                        C02M.A05("ScrubberPreviewThumbnailController.clearThumbnails", 1276937686);
                    } catch (Throwable th) {
                        th = th;
                        i = -1759906199;
                    }
                    try {
                        c42015Jtq.A03.clear();
                        C02M.A00(-1191748996);
                        C2D2.A04(c42015Jtq.A07);
                        c42015Jtq.A07 = null;
                        c42015Jtq.A0G = false;
                        c42015Jtq.A00 = -1;
                        c42015Jtq.A01 = -1;
                        c42015Jtq.A02 = -1;
                        C2D2.A04(c42015Jtq.A06);
                        C02M.A00(-1659861141);
                        this.A00 = null;
                    } catch (Throwable th2) {
                        th = th2;
                        i = 1789783195;
                        C02M.A00(i);
                        throw th;
                    }
                } catch (Throwable th3) {
                    C02M.A00(-1244313387);
                    throw th3;
                }
            }
            C02M.A00(-2099357637);
        } catch (Throwable th4) {
            C02M.A00(-1606143332);
            throw th4;
        }
    }

    /* JADX WARN: Finally extract failed */
    @Override // p000X.AbstractC36482HUz
    public void A0d(C6J9 c6j9, boolean z) {
        C24750yX.A0G(c6j9, 0);
        SeekBarPreviewThumbnailView seekBarPreviewThumbnailView = this.A01;
        if (seekBarPreviewThumbnailView != null) {
            String str = c6j9.A03.A0u;
            C42015Jtq c42015Jtq = this.A00;
            if (!C24750yX.areEqual(str, c42015Jtq != null ? c42015Jtq.A0E : null)) {
                A0N();
            }
            if (this.A00 == null) {
                HTL htl = this.A03;
                FbUserSession fbUserSession = c6j9.A01;
                AbstractC272018e.A0F(htl);
                try {
                    C18P.A1J(fbUserSession, str);
                    C42015Jtq c42015Jtq2 = new C42015Jtq();
                    c42015Jtq2.A04 = fbUserSession;
                    c42015Jtq2.A0C = seekBarPreviewThumbnailView;
                    c42015Jtq2.A0E = str;
                    c42015Jtq2.A0B = (K4V) C272118f.A01(115001);
                    c42015Jtq2.A08 = (C4KU) AbstractC36436HSr.A0p();
                    c42015Jtq2.A0A = (C5LB) AbstractC272018e.A05(49277);
                    c42015Jtq2.A03 = AbstractC36435HSq.A0f();
                    c42015Jtq2.A00 = -1;
                    c42015Jtq2.A01 = -1;
                    c42015Jtq2.A02 = -1;
                    c42015Jtq2.A09 = AbstractC165607oQ.A0K();
                    c42015Jtq2.A0F = (ExecutorService) AbstractC272018e.A05(16419);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A0D();
                    this.A00 = c42015Jtq2;
                } catch (Throwable th) {
                    AbstractC272018e.A0D();
                    throw th;
                }
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SeekBarPreviewThumbnailPlugin(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ SeekBarPreviewThumbnailPlugin(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SeekBarPreviewThumbnailPlugin(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}

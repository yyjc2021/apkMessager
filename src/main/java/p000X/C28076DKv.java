package p000X;

import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.channelimageediting.model.EmojiGradientModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.DKv */
/* loaded from: classes6.dex */
public final class C28076DKv implements InterfaceC30160EAu {
    public final /* synthetic */ C23335B4f A00;

    public C28076DKv(C23335B4f c23335B4f) {
        this.A00 = c23335B4f;
    }

    @Override // p000X.InterfaceC30160EAu
    public void C2h(E6N e6n) {
        C24750yX.A0G(e6n, 0);
        if (e6n instanceof EmojiGradientModel) {
            C23335B4f c23335B4f = this.A00;
            EmojiGradientModel emojiGradientModel = (EmojiGradientModel) e6n;
            c23335B4f.A0B = emojiGradientModel.emoji;
            c23335B4f.A0A = emojiGradientModel.integerGradientColors;
        }
        C23335B4f c23335B4f2 = this.A00;
        c23335B4f2.A0C = false;
        C23335B4f.A03(c23335B4f2);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0030  */
    @Override // p000X.InterfaceC30160EAu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void C2j(String str) {
        LithoView lithoView;
        String str2;
        C24750yX.A0G(str, 0);
        C23335B4f c23335B4f = this.A00;
        c23335B4f.A0B = str;
        ImmutableList immutableList = c23335B4f.A0A;
        C24750yX.A0G(immutableList, 0);
        if (C27816D5r.A01(immutableList)) {
            c23335B4f.A0C = false;
            lithoView = c23335B4f.A04;
            if (lithoView == null) {
                AbstractC1072652a.A01(lithoView);
                C23335B4f.A03(c23335B4f);
                return;
            }
            str2 = "lithoView";
        } else {
            C27109Cp0 c27109Cp0 = c23335B4f.A06;
            if (c27109Cp0 == null) {
                str2 = "channelImagePresets";
            } else {
                c23335B4f.A0A = c27109Cp0.A00.integerGradientColors;
                c23335B4f.A0C = false;
                lithoView = c23335B4f.A04;
                if (lithoView == null) {
                }
            }
        }
        C24750yX.A0O(str2);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC30160EAu
    public void C88(ImmutableList immutableList) {
        C24750yX.A0G(immutableList, 0);
        C23335B4f c23335B4f = this.A00;
        c23335B4f.A0A = immutableList;
        if (c23335B4f.A0B == null || !(!AbstractC18130li.A0Q(r0))) {
            C27109Cp0 c27109Cp0 = c23335B4f.A06;
            if (c27109Cp0 == null) {
                C24750yX.A0O("channelImagePresets");
                throw C0RU.createAndThrow();
            }
            c23335B4f.A0B = c27109Cp0.A00.emoji;
        }
        c23335B4f.A0C = false;
        C23335B4f.A03(c23335B4f);
    }

    @Override // p000X.InterfaceC30160EAu
    public void CP9() {
        ImmutableList immutableListM410of;
        C23335B4f c23335B4f = this.A00;
        c23335B4f.A0C = true;
        E6N e6n = c23335B4f.A05;
        if (e6n != null) {
            C0M4 c0m4 = c23335B4f.A0G.A00;
            String str = null;
            if (((C22937Au9) c0m4.get()).A02()) {
                if (e6n instanceof EmojiGradientModel) {
                    str = ((EmojiGradientModel) e6n).emoji;
                } else if (!(e6n instanceof C28078DKx)) {
                    throw AnonymousClass001.A0P("ThreadTileViewDataModel is unsupported");
                }
            }
            c23335B4f.A0B = str;
            E6N e6n2 = c23335B4f.A05;
            if (e6n2 != null) {
                if (!((C22937Au9) c0m4.get()).A02()) {
                    immutableListM410of = ImmutableList.m410of();
                    C24750yX.A0F(immutableListM410of);
                } else if (e6n2 instanceof EmojiGradientModel) {
                    immutableListM410of = ((EmojiGradientModel) e6n2).integerGradientColors;
                } else {
                    if (!(e6n2 instanceof C28078DKx)) {
                        throw AnonymousClass001.A0P("ThreadTileViewDataModel is unsupported");
                    }
                    immutableListM410of = C18N.A0c();
                }
                c23335B4f.A0A = immutableListM410of;
                C23335B4f.A03(c23335B4f);
                return;
            }
        }
        C24750yX.A0O("defaultChannelImage");
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x009a  */
    @Override // p000X.InterfaceC30160EAu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CRJ() {
        C34820Gfu c34820Gfu;
        ImmutableList immutableList;
        FbUserSession fbUserSession;
        MutableLiveData mutableLiveDataA00;
        C29961E3c c29961E3cA00;
        C23335B4f c23335B4f = this.A00;
        c23335B4f.A03 = ((GDQ) AbstractC165617oR.A0l(c23335B4f, 82473)).A01(c23335B4f.requireContext(), 2132019871);
        String str = "fbUserSession";
        if (c23335B4f.A01 != null) {
            C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1375));
            if (c62112rgA0A.isSampled()) {
                C23247Azf c23247Azf = new C23247Azf();
                ThreadKey threadKey = c23335B4f.A07;
                if (threadKey != null) {
                    c23247Azf.A07("id", C18O.A0g(threadKey));
                    ThreadKey threadKey2 = c23335B4f.A07;
                    if (threadKey2 != null) {
                        c23247Azf.A07("key", threadKey2.A0z());
                        AbstractC22352AkD.A1A(EnumC77263iL.A07, c23247Azf);
                        ImmutableList immutableList2 = c23335B4f.A0A;
                        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableList2);
                        Iterator<E> it = immutableList2.iterator();
                        while (it.hasNext()) {
                            arrayListA1R.add(AbstractC93754aD.A0t(AbstractC22363AkO.A0p(it)));
                        }
                        String strA0j = C18O.A0j(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, arrayListA1R, null);
                        c62112rgA0A.A7h(c23247Azf, "thread");
                        c62112rgA0A.A7f("emoji_type", c23335B4f.A0B);
                        c62112rgA0A.A7f("gradient", strA0j);
                        c62112rgA0A.Beo();
                        c34820Gfu = c23335B4f.A03;
                        if (c34820Gfu != null) {
                            str = "dialogBasedProgressIndicator";
                        } else {
                            c34820Gfu.ABM();
                            if (c23335B4f.A0C) {
                                C27589CyA c27589CyA = (C27589CyA) C273418w.A0D(c23335B4f.A0E);
                                FbUserSession fbUserSession2 = c23335B4f.A01;
                                if (fbUserSession2 != null) {
                                    C26786CjX c26786CjX = c23335B4f.A0I;
                                    ThreadKey threadKey3 = c23335B4f.A07;
                                    if (threadKey3 != null) {
                                        String string = c23335B4f.requireArguments().getString("parent_surface");
                                        String strA00 = (string != null && string.hashCode() == -2043555585 && string.equals("admin_onboarding_bottom_sheet")) ? AbstractC50862Ofx.A00(1) : null;
                                        C18O.A1K(fbUserSession2, 0, c26786CjX);
                                        ImmutableList immutableListM412of = ImmutableList.m412of((Object) 0, (Object) 0);
                                        C24750yX.A0C(immutableListM412of);
                                        mutableLiveDataA00 = ((C32925FfA) C273418w.A0D(c27589CyA.A00)).A00(fbUserSession2, threadKey3, immutableListM412of, null, strA00);
                                        c29961E3cA00 = C29961E3c.A00(c26786CjX, 33);
                                        mutableLiveDataA00.observeForever(new DGL(c29961E3cA00, 13));
                                        return;
                                    }
                                    C24750yX.A0O("threadKey");
                                }
                            } else {
                                String str2 = c23335B4f.A0B;
                                if (str2 != null) {
                                    if (C27816D5r.A01(c23335B4f.A0A)) {
                                        C27109Cp0 c27109Cp0 = c23335B4f.A06;
                                        if (c27109Cp0 != null) {
                                            immutableList = c27109Cp0.A00.integerGradientColors;
                                        }
                                        C24750yX.A0O("channelImagePresets");
                                    } else {
                                        immutableList = c23335B4f.A0A;
                                    }
                                    C27589CyA c27589CyA2 = (C27589CyA) C273418w.A0D(c23335B4f.A0E);
                                    fbUserSession = c23335B4f.A01;
                                    if (fbUserSession != null) {
                                        C26786CjX c26786CjX2 = c23335B4f.A0I;
                                        ThreadKey threadKey4 = c23335B4f.A07;
                                        if (threadKey4 != null) {
                                            String string2 = c23335B4f.requireArguments().getString("parent_surface");
                                            String strA002 = (string2 != null && string2.hashCode() == -2043555585 && string2.equals("admin_onboarding_bottom_sheet")) ? AbstractC50862Ofx.A00(1) : null;
                                            AbstractC22360AkL.A1N(c26786CjX2, immutableList);
                                            mutableLiveDataA00 = ((C32925FfA) C273418w.A0D(c27589CyA2.A00)).A00(fbUserSession, threadKey4, immutableList, str2, strA002);
                                            c29961E3cA00 = C29961E3c.A00(c26786CjX2, 33);
                                            mutableLiveDataA00.observeForever(new DGL(c29961E3cA00, 13));
                                            return;
                                        }
                                        C24750yX.A0O("threadKey");
                                    }
                                } else {
                                    C27109Cp0 c27109Cp02 = c23335B4f.A06;
                                    if (c27109Cp02 != null) {
                                        str2 = c27109Cp02.A00.emoji;
                                        if (C27816D5r.A01(c23335B4f.A0A)) {
                                        }
                                        C27589CyA c27589CyA22 = (C27589CyA) C273418w.A0D(c23335B4f.A0E);
                                        fbUserSession = c23335B4f.A01;
                                        if (fbUserSession != null) {
                                        }
                                    }
                                    C24750yX.A0O("channelImagePresets");
                                }
                            }
                        }
                        C24750yX.A0O(str);
                    }
                }
                C24750yX.A0O("threadKey");
            } else {
                c34820Gfu = c23335B4f.A03;
                if (c34820Gfu != null) {
                }
                C24750yX.A0O(str);
            }
        } else {
            C24750yX.A0O(str);
        }
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC30160EAu
    public void CUO() {
        C23335B4f c23335B4f = this.A00;
        c23335B4f.A0D = true;
        C23335B4f.A03(c23335B4f);
    }

    @Override // p000X.InterfaceC30160EAu
    public void CZ9(int i) {
        C23335B4f c23335B4f = this.A00;
        c23335B4f.A00 = i;
        LithoView lithoView = c23335B4f.A04;
        if (lithoView == null) {
            AbstractC22352AkD.A12();
            throw C0RU.createAndThrow();
        }
        AbstractC1072652a.A01(lithoView);
        C23335B4f.A03(c23335B4f);
    }
}

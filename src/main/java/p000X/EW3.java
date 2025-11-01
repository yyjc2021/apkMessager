package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.model.ChannelMember;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingFbGroupType;
import com.facebook.messaging.communitymessaging.model.Member;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EW3 extends C62082rd implements C4AH {
    public static final String __redex_internal_original_name = "OmnipickerRealtimeMemberSearchFragment";
    public FbUserSession A00;
    public InterfaceC875145m A01;
    public LithoView A02;
    public C34554GbR A03;
    public ThreadKey A04;
    public ThreadSummary A05;
    public GLJ A06;
    public C93784aG A07;
    public MigColorScheme A08;
    public Integer A09;
    public Long A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public boolean A0E;
    public C52712Wn A0G;
    public CommunityMessagingFbGroupType A0H;
    public final C52082Sn A0P = new C52082Sn();
    public final C273418w A0N = C273318u.A00(82872);
    public final C273418w A0L = C273518x.A00(83064);
    public final G8L A0T = (G8L) C272118f.A01(99747);
    public final C273418w A0M = AbstractC165607oQ.A0J();
    public final C273418w A0K = C273518x.A00(83065);
    public boolean A0F = true;
    public ArrayList A0J = AnonymousClass001.A0t();
    public ArrayList A0I = AnonymousClass001.A0t();
    public final C35247Gog A0X = new C35247Gog(this, 1);
    public final InterfaceC36305HNg A0V = new C35420Grk(this, 0);
    public final G7f A0S = new G7f(this);
    public final GoT A0R = new GoT();
    public final EOw A0O = new EOw(0);
    public final C35243Goc A0Q = new C35243Goc();
    public final C35246Gof A0W = new C35246Gof(this, 0);
    public final C45J A0U = C35288GpV.A00;

    /* JADX WARN: Code restructure failed: missing block: B:190:0x019d, code lost:
    
        if (r0 == null) goto L191;
     */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x01da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C32054EyE A01(C41681s6 c41681s6, EW3 ew3, ImmutableList immutableList, boolean z) {
        Long lValueOf;
        ThreadKey threadKey;
        long jA0w;
        boolean zA00;
        Integer num;
        boolean z2;
        FbUserSession fbUserSession;
        String strA0g;
        String str;
        Resources resources;
        C34554GbR c34554GbR = ew3.A03;
        String str2 = "viewModelController";
        if (c34554GbR != null) {
            HashMap map = new HashMap(c34554GbR.A0E);
            Integer num2 = ew3.A09;
            String str3 = "searchSurfaceType";
            if (num2 == null) {
                C24750yX.A0O(str3);
            } else {
                Integer num3 = C0RG.A0u;
                if (num2 == num3) {
                    ThreadKey threadKey2 = ew3.A04;
                    if (threadKey2 != null) {
                        jA0w = threadKey2.A04;
                        lValueOf = Long.valueOf(jA0w);
                        ew3.A0A = lValueOf;
                        if (lValueOf != null) {
                            long jLongValue = lValueOf.longValue();
                            C52712Wn c52712Wn = ew3.A0G;
                            if (c52712Wn == null) {
                                str3 = "communityCapabilitiesChecker";
                                C24750yX.A0O(str3);
                            } else {
                                zA00 = c52712Wn.A00(57, jLongValue);
                            }
                        } else {
                            zA00 = false;
                        }
                        num = ew3.A09;
                        if (num != null) {
                            if (num == C0RG.A00 || num == C0RG.A0N || num == C0RG.A0j || num == C0RG.A0Y) {
                                z2 = false;
                                Ev0 ev0A05 = C32054EyE.A05(c41681s6);
                                fbUserSession = ew3.A00;
                                if (fbUserSession != null) {
                                    str3 = "fbUserSession";
                                } else {
                                    ev0A05.A2Q(fbUserSession);
                                    ev0A05.A2Z(immutableList);
                                    ev0A05.A2a(ImmutableList.copyOf((Collection) ew3.A0J));
                                    Collection collectionValues = map.values();
                                    C24750yX.A0C(collectionValues);
                                    ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) AbstractC12100Xa.A0m(collectionValues));
                                    C32054EyE c32054EyE = ev0A05.A01;
                                    c32054EyE.A0R = immutableListCopyOf;
                                    ev0A05.A2e(z);
                                    c32054EyE.A1G = true;
                                    ev0A05.A02.set(21);
                                    ev0A05.A2V(ew3.A0X);
                                    ev0A05.A2U(ew3.A0W);
                                    ev0A05.A2h(true);
                                    C34554GbR c34554GbR2 = ew3.A03;
                                    if (c34554GbR2 != null) {
                                        G5p g5p = c34554GbR2.A08;
                                        if (g5p != null) {
                                            boolean z3 = g5p.A0B;
                                            ev0A05.A2i(z3);
                                            MigColorScheme migColorScheme = ew3.A08;
                                            if (migColorScheme == null) {
                                                str2 = "colorScheme";
                                            } else {
                                                ev0A05.A2Y(migColorScheme);
                                                C34441GSb c34441GSb = (C34441GSb) C273418w.A0D(ew3.A0L);
                                                C32054EyE c32054EyE2 = ev0A05.A01;
                                                c32054EyE2.A08 = c34441GSb;
                                                C34554GbR c34554GbR3 = ew3.A03;
                                                if (c34554GbR3 != null) {
                                                    c32054EyE2.A0c = c34554GbR3.A0C;
                                                    ev0A05.A2X(C2B8.A07);
                                                    c32054EyE2.A0y = z2;
                                                    c32054EyE2.A0z = false;
                                                    ev0A05.A2W(ew3.A0U);
                                                    Context context = ew3.getContext();
                                                    ev0A05.A01.A0V = (context == null || (resources = context.getResources()) == null) ? null : resources.getString(2132024473);
                                                    ev0A05.A02.set(3);
                                                    ev0A05.A2T(ew3.A0Q);
                                                    ev0A05.A2b("");
                                                    ev0A05.A2c(ew3.A0C);
                                                    C34554GbR c34554GbR4 = ew3.A03;
                                                    if (c34554GbR4 != null) {
                                                        ev0A05.A2d(((C126125wc) C273418w.A0D(C34554GbR.A00(c34554GbR4).A04)).A00.A0T());
                                                        InterfaceC36305HNg interfaceC36305HNg = ew3.A0V;
                                                        C32054EyE c32054EyE3 = ev0A05.A01;
                                                        c32054EyE3.A0L = interfaceC36305HNg;
                                                        ev0A05.A2f(false);
                                                        String str4 = ew3.A0D;
                                                        if (str4 == null) {
                                                            str2 = "sessionId";
                                                        } else {
                                                            c32054EyE3.A0n = str4;
                                                            GLJ glj = ew3.A06;
                                                            if (glj == null) {
                                                                str2 = "impressionItemAccumulator";
                                                            } else {
                                                                C44811xz c44811xzA01 = glj.A01();
                                                                C32054EyE c32054EyE4 = ev0A05.A01;
                                                                c32054EyE4.A07 = c44811xzA01;
                                                                ev0A05.A2g(true);
                                                                ev0A05.A2R(ew3.A0P);
                                                                ev0A05.A2S(ew3.A0R);
                                                                ev0A05.A2P(ew3.A0O);
                                                                c32054EyE4.A0u = true;
                                                                c32054EyE4.A0s = false;
                                                                c32054EyE4.A0t = true;
                                                                Integer num4 = ew3.A09;
                                                                if (num4 != null) {
                                                                    if (num4 != num3) {
                                                                        if (!zA00 || ew3.A08()) {
                                                                            strA0g = null;
                                                                        } else {
                                                                            ThreadKey threadKey3 = ew3.A04;
                                                                            if (threadKey3 != null) {
                                                                                strA0g = C18O.A0g(threadKey3);
                                                                            }
                                                                        }
                                                                        C32054EyE c32054EyE5 = ev0A05.A01;
                                                                        c32054EyE5.A0o = strA0g;
                                                                        if (zA00) {
                                                                        }
                                                                        c32054EyE5.A0d = str;
                                                                        c32054EyE5.A0B = !zA00 ? ew3.A05 : null;
                                                                        c32054EyE5.A09 = zA00 ? ew3.A0H : null;
                                                                        c32054EyE5.A1E = ew3.A0E;
                                                                        ev0A05.A01.A0T = ImmutableList.copyOf((Collection) ew3.A0I);
                                                                        C32054EyE c32054EyEA2N = ev0A05.A2N();
                                                                        C24750yX.A0C(c32054EyEA2N);
                                                                        return c32054EyEA2N;
                                                                    }
                                                                    ThreadKey threadKey4 = ew3.A04;
                                                                    if (threadKey4 != null) {
                                                                        strA0g = AbstractC22353AkE.A0x(threadKey4);
                                                                        C32054EyE c32054EyE52 = ev0A05.A01;
                                                                        c32054EyE52.A0o = strA0g;
                                                                        if (zA00) {
                                                                            str = null;
                                                                        } else {
                                                                            str = ew3.A0B;
                                                                            if (str == null) {
                                                                                str2 = "groupId";
                                                                            }
                                                                        }
                                                                        c32054EyE52.A0d = str;
                                                                        c32054EyE52.A0B = !zA00 ? ew3.A05 : null;
                                                                        c32054EyE52.A09 = zA00 ? ew3.A0H : null;
                                                                        c32054EyE52.A1E = ew3.A0E;
                                                                        ev0A05.A01.A0T = ImmutableList.copyOf((Collection) ew3.A0I);
                                                                        C32054EyE c32054EyEA2N2 = ev0A05.A2N();
                                                                        C24750yX.A0C(c32054EyEA2N2);
                                                                        return c32054EyEA2N2;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    C24750yX.A0O(str2);
                                }
                            } else {
                                z2 = true;
                                if (num == num3) {
                                }
                                Ev0 ev0A052 = C32054EyE.A05(c41681s6);
                                fbUserSession = ew3.A00;
                                if (fbUserSession != null) {
                                }
                            }
                        }
                        C24750yX.A0O(str3);
                    }
                    C24750yX.A0O("threadKey");
                } else {
                    if (ew3.A08()) {
                        threadKey = ew3.A04;
                    } else {
                        ThreadSummary threadSummary = ew3.A05;
                        if (threadSummary == null || (threadKey = threadSummary.A0g) == null) {
                            lValueOf = null;
                            ew3.A0A = lValueOf;
                            if (lValueOf != null) {
                            }
                            num = ew3.A09;
                            if (num != null) {
                            }
                            C24750yX.A0O(str3);
                        }
                    }
                    jA0w = threadKey.A0w();
                    lValueOf = Long.valueOf(jA0w);
                    ew3.A0A = lValueOf;
                    if (lValueOf != null) {
                    }
                    num = ew3.A09;
                    if (num != null) {
                    }
                    C24750yX.A0O(str3);
                }
            }
        } else {
            C24750yX.A0O(str2);
        }
        throw C0RU.createAndThrow();
    }

    public static final void A02(LithoView lithoView, EW3 ew3) {
        ViewGroup.LayoutParams layoutParams = lithoView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = ew3.A0F ? -2 : -1;
            lithoView.getParent();
        }
    }

    public static final void A03(EW3 ew3) {
        String str;
        A04(ew3);
        LithoView lithoView = ew3.A02;
        if (lithoView == null) {
            str = "contentView";
        } else {
            TextView textView = (TextView) JD8.A00(lithoView, "omnipicker_search_bar_tag");
            if (textView != null) {
                textView.setText("");
            }
            C34554GbR c34554GbR = ew3.A03;
            str = "viewModelController";
            if (c34554GbR != null) {
                C30460EOi c30460EOiA00 = C34554GbR.A00(c34554GbR);
                MutableLiveData mutableLiveData = c30460EOiA00.A00;
                if (!C24750yX.areEqual(mutableLiveData.getValue(), false)) {
                    AbstractC22360AkL.A13(mutableLiveData, c30460EOiA00.A03, false);
                }
                C34554GbR c34554GbR2 = ew3.A03;
                if (c34554GbR2 != null) {
                    C30460EOi c30460EOiA002 = C34554GbR.A00(c34554GbR2);
                    MutableLiveData mutableLiveData2 = c30460EOiA002.A01;
                    if (!C24750yX.areEqual(mutableLiveData2.getValue(), "")) {
                        AbstractC22360AkL.A13(mutableLiveData2, c30460EOiA002.A03, "");
                    }
                    C34554GbR c34554GbR3 = ew3.A03;
                    if (c34554GbR3 != null) {
                        C34554GbR.A00(c34554GbR3).A02.postValue(null);
                        return;
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A04(EW3 ew3) {
        LithoView lithoView = ew3.A02;
        if (lithoView == null) {
            C24750yX.A0O("contentView");
            throw C0RU.createAndThrow();
        }
        View viewA00 = JD8.A00(lithoView, "omnipicker_search_bar_tag");
        if (viewA00 != null) {
            AbstractC22359AkK.A1A(viewA00, AbstractC22361AkM.A07(ew3.requireContext()));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A05(EW3 ew3) {
        GLJ glj;
        GLJ glj2 = ew3.A06;
        String str = "impressionItemAccumulator";
        if (glj2 != null) {
            ImmutableList immutableListA02 = glj2.A02();
            C24750yX.A0C(immutableListA02);
            Integer num = ew3.A09;
            if (num == null) {
                str = "searchSurfaceType";
            } else if (num == C0RG.A00) {
                C34441GSb c34441GSb = (C34441GSb) C273418w.A0D(ew3.A0L);
                if (ew3.A00 == null) {
                    str = "fbUserSession";
                } else {
                    C34554GbR c34554GbR = ew3.A03;
                    if (c34554GbR == null) {
                        str = "viewModelController";
                    } else {
                        String str2 = c34554GbR.A0C;
                        if (str2 == null) {
                            str2 = "";
                        }
                        c34441GSb.A08(str2, immutableListA02);
                        glj = ew3.A06;
                        if (glj != null) {
                            glj.A0B.clear();
                            return;
                        }
                    }
                }
            } else {
                glj = ew3.A06;
                if (glj != null) {
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A06(EW3 ew3, InterfaceC36423HSd interfaceC36423HSd, User user, int i, int i2) {
        C34441GSb c34441GSb = (C34441GSb) C273418w.A0D(ew3.A0L);
        String strA1H = ECF.A1H(user);
        C34554GbR c34554GbR = ew3.A03;
        if (c34554GbR == null) {
            C24750yX.A0O("viewModelController");
        } else {
            String str = c34554GbR.A0C;
            if (str == null) {
                str = "";
            }
            c34441GSb.A06(interfaceC36423HSd, strA1H, str, i, i2);
            Integer num = ew3.A09;
            String str2 = "searchSurfaceType";
            if (num != null) {
                if (num == C0RG.A00 || num == C0RG.A0N || num == C0RG.A0j || num == C0RG.A0Y || num == C0RG.A0u) {
                    C34554GbR c34554GbR2 = ew3.A03;
                    if (c34554GbR2 != null) {
                        c34554GbR2.A0G = true;
                        A07(ew3, user);
                        return;
                    }
                } else {
                    GLJ glj = ew3.A06;
                    if (glj == null) {
                        str2 = "impressionItemAccumulator";
                    } else {
                        glj.A03(false);
                        A05(ew3);
                        C34554GbR c34554GbR3 = ew3.A03;
                        if (c34554GbR3 != null) {
                            if (c34554GbR3.A0D.get(strA1H) == null) {
                                return;
                            }
                            C34554GbR c34554GbR4 = ew3.A03;
                            if (c34554GbR4 != null) {
                                Object obj = c34554GbR4.A0D.get(strA1H);
                                if (obj == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                Member member = ((ChannelMember) obj).A05;
                                if (member == null) {
                                    return;
                                }
                                C34554GbR c34554GbR5 = ew3.A03;
                                if (c34554GbR5 != null) {
                                    C30460EOi c30460EOiA00 = C34554GbR.A00(c34554GbR5);
                                    AbstractC22357AkI.A0G(c30460EOiA00.A03).A00(c30460EOiA00.A02, C18N.A17(user, member));
                                    return;
                                }
                            }
                        }
                    }
                }
                C24750yX.A0O("viewModelController");
            }
            C24750yX.A0O(str2);
        }
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A07(EW3 ew3, User user) {
        InterfaceC875145m interfaceC875145m;
        InterfaceC875145m interfaceC875145m2 = ew3.A01;
        String str = "contentViewManager";
        if (interfaceC875145m2 != null) {
            if (!interfaceC875145m2.Baj()) {
                return;
            }
            A03(ew3);
            C0X0 c0x0BH4 = ew3.requireActivity().BH4();
            Bundle bundleA0G = C18N.A0G();
            if (user != null) {
                bundleA0G.putParcelable("realtime_selected_user", user);
                C34554GbR c34554GbR = ew3.A03;
                if (c34554GbR == null) {
                    str = "viewModelController";
                } else {
                    bundleA0G.putParcelable("realtime_selected_channel_member", (Parcelable) c34554GbR.A0D.get(user.A17));
                    c0x0BH4.A1P("realtime_request_key", bundleA0G);
                    interfaceC875145m = ew3.A01;
                    if (interfaceC875145m != null) {
                        String str2 = ew3.mTag;
                        if (str2 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        interfaceC875145m.Coh(str2);
                        return;
                    }
                }
            } else {
                c0x0BH4.A1P("realtime_request_key", bundleA0G);
                interfaceC875145m = ew3.A01;
                if (interfaceC875145m != null) {
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    private final boolean A08() {
        Integer num = this.A09;
        if (num != null) {
            return num == C0RG.A0j || num == C0RG.A0Y;
        }
        C24750yX.A0O("searchSurfaceType");
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x00c9, code lost:
    
        if (r0 != null) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x00d3, code lost:
    
        if (r0 == null) goto L108;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00b1  */
    @Override // p000X.AbstractC883449r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A16() throws NumberFormatException {
        ThreadKey threadKey;
        long jA0w;
        C34554GbR c34554GbR;
        LithoView lithoView;
        Integer num = this.A09;
        Long lValueOf = null;
        if (num == null) {
            C24750yX.A0O("searchSurfaceType");
        } else if (num == C0RG.A0u) {
            ThreadKey threadKey2 = this.A04;
            if (threadKey2 != null) {
                jA0w = threadKey2.A04;
                lValueOf = Long.valueOf(jA0w);
                this.A0A = lValueOf;
                c34554GbR = this.A03;
                String str = "viewModelController";
                if (c34554GbR != null) {
                    String str2 = this.A0B;
                    if (str2 == null) {
                        str = "groupId";
                    } else {
                        long j = Long.parseLong(str2);
                        ThreadKey threadKey3 = this.A04;
                        if (threadKey3 != null) {
                            C273418w.A0G(c34554GbR.A05);
                            Context context = c34554GbR.A00;
                            FbUserSession fbUserSession = c34554GbR.A03;
                            Integer num2 = c34554GbR.A0A;
                            C18P.A1I(context, fbUserSession);
                            C24750yX.A0G(num2, 6);
                            G5p g5p = new G5p();
                            g5p.A01 = context;
                            g5p.A02 = fbUserSession;
                            g5p.A00 = j;
                            g5p.A09 = lValueOf;
                            g5p.A06 = threadKey3;
                            g5p.A08 = num2;
                            g5p.A03 = AbstractC22354AkF.A0J();
                            g5p.A04 = C273518x.A00(68565);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c34554GbR.A08 = g5p;
                            C34554GbR c34554GbR2 = this.A03;
                            if (c34554GbR2 != null) {
                                ThreadSummary threadSummary = this.A05;
                                requireContext();
                                if (threadSummary != null) {
                                    SettableFuture settableFutureA00 = AbstractC33028Fig.A00(c34554GbR2.A03, threadSummary);
                                    settableFutureA00.addListener(new RunnableC36022HBq(c34554GbR2, settableFutureA00), AbstractC93734aB.A1F(16437));
                                }
                                Integer num3 = this.A09;
                                if (num3 != null) {
                                    if (num3 == C0RG.A00) {
                                        lithoView = this.A02;
                                        if (lithoView == null) {
                                            A02(lithoView, this);
                                            return;
                                        }
                                        str = "contentView";
                                    } else {
                                        C34554GbR c34554GbR3 = this.A03;
                                        if (c34554GbR3 != null) {
                                            ECG.A1C(getViewLifecycleOwner(), C34554GbR.A00(c34554GbR3).A02, new C29961E3c(this, 40), 11);
                                            lithoView = this.A02;
                                            if (lithoView == null) {
                                            }
                                        }
                                    }
                                }
                                C24750yX.A0O("searchSurfaceType");
                            }
                        }
                    }
                }
                C24750yX.A0O(str);
            }
            C24750yX.A0O("threadKey");
        } else if (A08()) {
            threadKey = this.A04;
        } else {
            Integer num4 = this.A09;
            if (num4 != null) {
                if (num4 != C0RG.A01) {
                    ThreadSummary threadSummary2 = this.A05;
                    if (threadSummary2 != null) {
                        threadKey = threadSummary2.A0g;
                    }
                    this.A0A = lValueOf;
                    c34554GbR = this.A03;
                    String str3 = "viewModelController";
                    if (c34554GbR != null) {
                    }
                    C24750yX.A0O(str3);
                }
                jA0w = threadKey.A0w();
                lValueOf = Long.valueOf(jA0w);
                this.A0A = lValueOf;
                c34554GbR = this.A03;
                String str32 = "viewModelController";
                if (c34554GbR != null) {
                }
                C24750yX.A0O(str32);
            }
            C24750yX.A0O("searchSurfaceType");
        }
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0126  */
    @Override // p000X.C62082rd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1S(Bundle bundle) {
        String str;
        Integer num;
        String string;
        ArrayList parcelableArrayList;
        ArrayList parcelableArrayList2;
        Long l;
        String str2;
        this.A00 = C18P.A0L(this);
        Bundle bundleRequireArguments = bundle == null ? requireArguments() : bundle;
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession != null) {
            this.A0G = (C52712Wn) ECG.A0r(this, fbUserSession, 67855);
            this.A07 = AbstractC22358AkJ.A0l();
            Parcelable parcelable = bundleRequireArguments.getParcelable("thread_key");
            if (parcelable == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            this.A04 = (ThreadKey) parcelable;
            String string2 = bundleRequireArguments.getString("group_id");
            if (string2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            this.A0B = string2;
            String string3 = bundleRequireArguments.getString("session_id");
            if (string3 == null) {
                string3 = C18P.A0i();
            }
            this.A0D = string3;
            int i = bundleRequireArguments.getInt("realtime_search_surface_type");
            Integer[] numArrA00 = C0RG.A00(21);
            int length = numArrA00.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                Integer num2 = numArrA00[i2];
                if (AbstractC33070FjS.A00(num2) != i) {
                    i2++;
                } else if (num2 != null) {
                    this.A09 = num2;
                    this.A05 = ECF.A0o(bundleRequireArguments, "thread_summary");
                    this.A0H = AbstractC22720AqQ.A00(AbstractC22356AkH.A0h(bundleRequireArguments, "fb_group_type"));
                    this.A0E = bundleRequireArguments.getBoolean("is_direct_message_invites_enabled");
                    this.A06 = this.A0T.A00(getContext(), C2B8.A07);
                    Integer num3 = this.A09;
                    str = "searchSurfaceType";
                    if (num3 != null) {
                        int iIntValue = num3.intValue();
                        if (iIntValue == 0) {
                            num = C0RG.A00;
                        } else if (iIntValue == 1) {
                            num = C0RG.A0N;
                        } else {
                            if (iIntValue != 2) {
                                if (iIntValue == 3) {
                                    num = C0RG.A0j;
                                }
                                if (bundle != null || (string = bundle.getString("query")) == null) {
                                    string = "";
                                }
                                this.A0C = string;
                                parcelableArrayList = bundleRequireArguments.getParcelableArrayList("selected_members");
                                if (parcelableArrayList == null) {
                                    parcelableArrayList = AnonymousClass001.A0t();
                                }
                                this.A0J = parcelableArrayList;
                                parcelableArrayList2 = bundleRequireArguments.getParcelableArrayList("selected_group_threads");
                                if (parcelableArrayList2 == null) {
                                    parcelableArrayList2 = AnonymousClass001.A0t();
                                }
                                this.A0I = parcelableArrayList2;
                                return;
                            }
                            num = C0RG.A0Y;
                        }
                        C0M4 c0m4 = this.A0L.A00;
                        C34441GSb c34441GSb = (C34441GSb) c0m4.get();
                        if (c34441GSb.A05 == null || c34441GSb.A02 == null) {
                            ThreadKey threadKey = this.A04;
                            if (threadKey == null) {
                                C24750yX.A0O("threadKey");
                                throw C0RU.createAndThrow();
                            }
                            Long lA0j = AbstractC165617oR.A0j(threadKey);
                            Integer num4 = this.A09;
                            if (num4 != null) {
                                if (num4 != C0RG.A0u) {
                                    l = null;
                                    if (!A08()) {
                                    }
                                    C34441GSb c34441GSb2 = (C34441GSb) c0m4.get();
                                    str2 = this.A0D;
                                    if (str2 != null) {
                                        str = "sessionId";
                                    } else {
                                        String str3 = this.A0B;
                                        if (str3 == null) {
                                            str = "groupId";
                                        } else {
                                            Long lA0c = C18O.A0c(str3);
                                            boolean zA08 = A08();
                                            c34441GSb2.A05 = str2;
                                            c34441GSb2.A02 = lA0c;
                                            c34441GSb2.A03 = l;
                                            c34441GSb2.A06 = zA08;
                                            c34441GSb2.A00 = C34441GSb.A00(c34441GSb2, num);
                                            c34441GSb2.A01 = num;
                                            c34441GSb2.A04 = null;
                                        }
                                    }
                                }
                                l = lA0j;
                                C34441GSb c34441GSb22 = (C34441GSb) c0m4.get();
                                str2 = this.A0D;
                                if (str2 != null) {
                                }
                            }
                        } else {
                            ((C34441GSb) c0m4.get()).A07(num);
                        }
                        if (bundle != null) {
                            string = "";
                        }
                        this.A0C = string;
                        parcelableArrayList = bundleRequireArguments.getParcelableArrayList("selected_members");
                        if (parcelableArrayList == null) {
                        }
                        this.A0J = parcelableArrayList;
                        parcelableArrayList2 = bundleRequireArguments.getParcelableArrayList("selected_group_threads");
                        if (parcelableArrayList2 == null) {
                        }
                        this.A0I = parcelableArrayList2;
                        return;
                    }
                }
            }
            throw AnonymousClass001.A0P("Required value was null.");
        }
        str = "fbUserSession";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C4AH
    public boolean Bqr() {
        C34554GbR c34554GbR = this.A03;
        if (c34554GbR == null) {
            C24750yX.A0O("viewModelController");
            throw C0RU.createAndThrow();
        }
        c34554GbR.A0G = true;
        A07(this, null);
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String str;
        int iA02 = C0DX.A02(-931646597);
        C24750yX.A0G(layoutInflater, 0);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        this.A08 = AbstractC22362AkN.A0k(this);
        C273418w.A0G(this.A0N);
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Context contextRequireContext = requireContext();
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            str = "fbUserSession";
        } else {
            G7f g7f = this.A0S;
            Integer num = this.A09;
            if (num == null) {
                str = "searchSurfaceType";
            } else {
                ThreadSummary threadSummary = this.A05;
                C24750yX.A0G(g7f, 5);
                C34554GbR c34554GbR = new C34554GbR();
                c34554GbR.A02 = fragmentActivityRequireActivity;
                c34554GbR.A00 = contextRequireContext;
                c34554GbR.A03 = fbUserSession;
                c34554GbR.A01 = this;
                c34554GbR.A06 = g7f;
                c34554GbR.A0A = num;
                c34554GbR.A09 = threadSummary;
                c34554GbR.A05 = C273318u.A01(contextRequireContext, 100102);
                c34554GbR.A04 = AbstractC22354AkF.A0J();
                c34554GbR.A0F = AnonymousClass016.A01(new C29673DwS(c34554GbR, 35));
                c34554GbR.A0C = "";
                c34554GbR.A0E = C18N.A10();
                c34554GbR.A0D = C18N.A10();
                getLifecycle().addObserver(c34554GbR);
                c34554GbR.A07 = new G7g(c34554GbR);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A03 = c34554GbR;
                c34554GbR.A0G = false;
                LithoView lithoViewA0E = ECH.A0E(this);
                MigColorScheme migColorScheme = this.A08;
                if (migColorScheme != null) {
                    ECF.A1L(lithoViewA0E, migColorScheme);
                    this.A0F = true;
                    C41681s6 c41681s6 = lithoViewA0E.A0A;
                    C24750yX.A0C(c41681s6);
                    lithoViewA0E.A10(A01(c41681s6, this, C18N.A0c(), true));
                    A02(lithoViewA0E, this);
                    this.A02 = lithoViewA0E;
                    C0DX.A08(-1054989931, iA02);
                    return lithoViewA0E;
                }
                str = "colorScheme";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        String str;
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        String str2 = this.A0D;
        if (str2 == null) {
            str = "sessionId";
        } else {
            bundle.putString("session_id", str2);
            String str3 = this.A0B;
            if (str3 == null) {
                str = "groupId";
            } else {
                bundle.putString("group_id", str3);
                ThreadKey threadKey = this.A04;
                if (threadKey == null) {
                    str = "threadKey";
                } else {
                    ECF.A1K(bundle, threadKey);
                    Integer num = this.A09;
                    if (num != null) {
                        bundle.putInt("realtime_search_surface_type", AbstractC33070FjS.A00(num));
                        bundle.putString("query", this.A0C);
                        bundle.putParcelable("thread_summary", this.A05);
                        return;
                    }
                    str = "searchSurfaceType";
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A01 = AbstractC44921yC.A00(view);
    }
}

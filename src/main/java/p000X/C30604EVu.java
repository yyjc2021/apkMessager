package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.channelcreation.channelcreationmodel.ChannelCreationRequestStatus;
import com.facebook.messaging.communitymessaging.channelcreation.channelcreationmodel.ChannelCreationViewState;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingFbGroupType;
import com.facebook.messaging.communitymessaging.model.Member;
import com.facebook.messaging.data.communitymessaging.memberlist.model.CommunityMemberListSource;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.omnipicker.plugins.interfaces.secondaryomnipickercomponent.SecondaryOmnipickerComponentExtras;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.google.common.collect.ImmutableList;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.EVu */
/* loaded from: classes7.dex */
public final class C30604EVu extends C62082rd implements InterfaceC83863v3, C4AH {
    public static final GJP A0d = new GJP();
    public static final int A0e = View.generateViewId();
    public static final C52082Sn A0f = new C52082Sn();
    public static final String __redex_internal_original_name = "OmnipickerInviteToChannelFragment";
    public FbUserSession A00;
    public InterfaceC875145m A01;
    public C0M4 A02;
    public LithoView A03;
    public ChannelCreationViewState A04;
    public C34558GbV A05;
    public GCU A06;
    public G9M A07;
    public GLJ A08;
    public FSw A09;
    public MigColorScheme A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public final C27797D4s A0Q = new C27797D4s();
    public final Map A0R = C18N.A10();
    public final Map A0S = C18N.A10();
    public final C0K4 A0U = AnonymousClass016.A01(new C29673DwS(this, 34));
    public final C0K4 A0T = AnonymousClass016.A01(new C29673DwS(this, 33));
    public final C273418w A0L = C273318u.A00(147702);
    public final C273418w A0G = C273318u.A02(this, 82550);
    public final C273418w A0I = AbstractC22354AkF.A0S();
    public final C273418w A0J = C273518x.A00(83064);
    public final G8L A0Y = (G8L) C272118f.A01(99747);
    public final C273418w A0M = C273518x.A00(16469);
    public final C273418w A0N = C273318u.A02(this, 67082);
    public final C273418w A0H = C273518x.A00(83065);
    public final C273418w A0K = C273518x.A00(68618);
    public final C45J A0Z = new C35287GpU(this, 0);
    public final C35244God A0b = new C35244God(this, 0);
    public final C35245Goe A0X = new C35245Goe();
    public final C33724FuZ A0P = new C33724FuZ(this);
    public final C35247Gog A0c = new C35247Gog(this, 0);
    public final C35458Gsc A0W = new C35458Gsc(this);
    public final GoU A0a = new GoU(this, 0);
    public final C30471EOy A0V = new C30471EOy(this, 1);
    public final View.OnClickListener A0F = ViewOnClickListenerC34510Gai.A00(this, 15);
    public final C33723FuY A0O = new C33723FuY(this);

    /* JADX WARN: Removed duplicated region for block: B:170:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x019b A[PHI: r17
      0x019b: PHI (r17v1 java.lang.String) = 
      (r17v0 java.lang.String)
      (r17v0 java.lang.String)
      (r17v0 java.lang.String)
      (r17v0 java.lang.String)
      (r17v0 java.lang.String)
      (r17v0 java.lang.String)
      (r17v0 java.lang.String)
      (r17v0 java.lang.String)
      (r17v0 java.lang.String)
      (r17v0 java.lang.String)
      (r17v0 java.lang.String)
      (r17v0 java.lang.String)
      (r17v0 java.lang.String)
      (r17v0 java.lang.String)
      (r17v0 java.lang.String)
      (r17v0 java.lang.String)
      (r17v0 java.lang.String)
      (r17v2 java.lang.String)
      (r17v0 java.lang.String)
      (r17v3 java.lang.String)
     binds: [B:147:0x0007, B:151:0x001f, B:173:0x009f, B:175:0x00c3, B:182:0x00d9, B:184:0x00ef, B:198:0x0155, B:273:0x02d0, B:208:0x017d, B:216:0x01c9, B:228:0x01ed, B:245:0x0238, B:252:0x0250, B:256:0x0277, B:249:0x0242, B:232:0x0209, B:236:0x0217, B:211:0x0199, B:192:0x0132, B:283:0x02ee] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:246:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x02fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final C32054EyE A01(ImmutableList immutableList) throws Resources.NotFoundException {
        LithoView lithoView;
        C34558GbV c34558GbV;
        Context context;
        Resources resources;
        String strA0l;
        C34558GbV c34558GbV2;
        List listA0j;
        String string;
        C34558GbV c34558GbV3;
        C34558GbV c34558GbV4;
        Context context2;
        Resources resources2;
        Resources resources3;
        Resources resources4;
        ThreadKey threadKey;
        C34558GbV c34558GbV5 = this.A05;
        String str = "viewDataModel";
        C35454GsY c35454GsY = null;
        if (c34558GbV5 != null) {
            HashMap map = new HashMap(c34558GbV5.A0i);
            FbUserSession fbUserSession = this.A00;
            if (fbUserSession != null) {
                C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 67855);
                C34558GbV c34558GbV6 = this.A05;
                if (c34558GbV6 == null) {
                    C24750yX.A0O(str);
                } else {
                    MigColorScheme migColorScheme = this.A0A;
                    if (migColorScheme != null) {
                        C0X0 c0x0 = this.mFragmentManager;
                        C24750yX.A0C(c0x0);
                        if (c34558GbV6.A0r && c34558GbV6.A0K == null) {
                            ThreadSummary threadSummary = c34558GbV6.A0P;
                            String str2 = (threadSummary == null || (threadKey = threadSummary.A0i) == null || !threadKey.A1J()) ? "StandaloneMessengerCommunitiesDynamicOptions" : "PublicChannels";
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            String str3 = c34558GbV6.A0e;
                            String str4 = c34558GbV6.A0a;
                            String str5 = c34558GbV6.A05().parentSurface;
                            String str6 = c34558GbV6.A0b;
                            FbUserSession fbUserSession2 = c34558GbV6.A07;
                            Pj8 pj8 = c34558GbV6.A06;
                            if (pj8 != null) {
                                C26713CiM c26713CiM = (C26713CiM) C1Y5.A00("com_facebook_messaging_communitymessaging_plugins_interfaces_externalsharehscrollbutton_ExternalShareHscrollButtonInterfaceSpec", str2, new Object[]{migColorScheme, c0x0, threadSummary, str3, str4, str5, str6, fbUserSession2, pj8});
                                FSY fsy = new FSY();
                                fsy.A00 = c26713CiM;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c34558GbV6.A0K = fsy;
                                lithoView = this.A03;
                                if (lithoView == null) {
                                }
                            }
                            str = "creationFlowEntrypoint";
                            C24750yX.A0O(str);
                        } else {
                            lithoView = this.A03;
                            if (lithoView == null) {
                                Ev0 ev0A05 = C32054EyE.A05(lithoView.A0A);
                                FbUserSession fbUserSession3 = this.A00;
                                if (fbUserSession3 != null) {
                                    ev0A05.A2Q(fbUserSession3);
                                    ev0A05.A2Z(immutableList);
                                    C34558GbV c34558GbV7 = this.A05;
                                    if (c34558GbV7 != null) {
                                        ev0A05.A2a(ImmutableList.copyOf((Collection) ECG.A17(c34558GbV7.A0m)));
                                        Collection collectionValues = map.values();
                                        C24750yX.A0C(collectionValues);
                                        ev0A05.A01.A0R = ImmutableList.copyOf((Collection) AbstractC12100Xa.A0m(collectionValues));
                                        C34558GbV c34558GbV8 = this.A05;
                                        if (c34558GbV8 != null) {
                                            if (!c34558GbV8.A0p) {
                                                boolean z = c34558GbV8.A0m.isEmpty();
                                                C32054EyE c32054EyE = ev0A05.A01;
                                                c32054EyE.A15 = z;
                                                C34558GbV c34558GbV9 = this.A05;
                                                if (c34558GbV9 != null) {
                                                    c32054EyE.A1E = c34558GbV9.A0p;
                                                    ImmutableList immutableListA00 = AbstractC07670Bu.A00(c34558GbV9.A0l.values());
                                                    C32054EyE c32054EyE2 = ev0A05.A01;
                                                    c32054EyE2.A0T = immutableListA00;
                                                    C34558GbV c34558GbV10 = this.A05;
                                                    if (c34558GbV10 != null) {
                                                        ev0A05.A2e(c34558GbV10.A0s);
                                                        boolean z2 = false;
                                                        ev0A05.A02.set(21);
                                                        ev0A05.A2V(this.A0c);
                                                        ev0A05.A2U(this.A0X);
                                                        ev0A05.A2h(c34558GbV10.A0u);
                                                        ev0A05.A2i(false);
                                                        MigColorScheme migColorScheme2 = this.A0A;
                                                        if (migColorScheme2 != null) {
                                                            ev0A05.A2Y(migColorScheme2);
                                                            ev0A05.A2X(C2B8.A07);
                                                            c32054EyE2.A0z = false;
                                                            ev0A05.A2W(this.A0Z);
                                                            Context context3 = getContext();
                                                            String string2 = null;
                                                            if (context3 == null || (resources4 = context3.getResources()) == null) {
                                                                ev0A05.A01.A0V = string2;
                                                                ev0A05.A02.set(3);
                                                                ev0A05.A2T(this.A0b);
                                                                c34558GbV = this.A05;
                                                                if (c34558GbV != null) {
                                                                    if (c34558GbV.A01 == AbstractC33026Fie.A00(C0RG.A0C)) {
                                                                        Context context4 = getContext();
                                                                        if (context4 != null && (resources3 = context4.getResources()) != null) {
                                                                            strA0l = resources3.getString(2132020414);
                                                                            if (strA0l == null) {
                                                                            }
                                                                            ev0A05.A2b(strA0l);
                                                                            c34558GbV2 = this.A05;
                                                                            if (c34558GbV2 != null) {
                                                                                ev0A05.A2c(c34558GbV2.A0d);
                                                                                ev0A05.A2d(true);
                                                                                ev0A05.A2f(c34558GbV2.A0t);
                                                                                ev0A05.A01.A0n = c34558GbV2.A07();
                                                                                GLJ glj = this.A08;
                                                                                if (glj == null) {
                                                                                    str = "impressionItemAccumulator";
                                                                                } else {
                                                                                    ev0A05.A01.A07 = glj.A01();
                                                                                    ev0A05.A2g(true);
                                                                                    ev0A05.A2R(A0f);
                                                                                    ev0A05.A2S(this.A0a);
                                                                                    ev0A05.A2P(this.A0V);
                                                                                    ev0A05.A01.A0u = !A0K();
                                                                                    C34558GbV c34558GbV11 = this.A05;
                                                                                    if (c34558GbV11 != null) {
                                                                                        Integer num = c34558GbV11.A0V;
                                                                                        Integer num2 = C0RG.A01;
                                                                                        if (num == num2 || (c34558GbV11.A01 == AbstractC33026Fie.A00(num2) && num == C0RG.A0j)) {
                                                                                            z2 = true;
                                                                                        }
                                                                                        ev0A05.A01.A0t = z2;
                                                                                        FSw fSw = this.A09;
                                                                                        if (fSw == null) {
                                                                                            listA0j = null;
                                                                                        } else {
                                                                                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                                                                                            for (String str7 : fSw.A00.A00.B1f()) {
                                                                                                arrayListA0t.add(fSw.A00.A00.BCQ(str7));
                                                                                            }
                                                                                            listA0j = AbstractC12100Xa.A0j(AbstractC12100Xa.A0m(arrayListA0t));
                                                                                        }
                                                                                        C32054EyE c32054EyE3 = ev0A05.A01;
                                                                                        c32054EyE3.A0q = listA0j;
                                                                                        C34558GbV c34558GbV12 = this.A05;
                                                                                        if (c34558GbV12 != null) {
                                                                                            c32054EyE3.A0B = c34558GbV12.A0P;
                                                                                            c32054EyE3.A0j = c34558GbV12.A0e;
                                                                                            c32054EyE3.A0s = true;
                                                                                            if (c34558GbV12.A01 != AbstractC33026Fie.A00(num2)) {
                                                                                                C52712Wn c52712Wn = (C52712Wn) c29931LmA0L.get();
                                                                                                C34558GbV c34558GbV13 = this.A05;
                                                                                                if (c34558GbV13 != null) {
                                                                                                    if (c52712Wn.A00(57, c34558GbV13.A02)) {
                                                                                                        C34558GbV c34558GbV14 = this.A05;
                                                                                                        if (c34558GbV14 != null) {
                                                                                                            if (c34558GbV14.A0V == C0RG.A00 && (context2 = getContext()) != null && (resources2 = context2.getResources()) != null) {
                                                                                                                string = resources2.getString(2132032654);
                                                                                                            }
                                                                                                            ev0A05.A01.A0h = string;
                                                                                                            c34558GbV3 = this.A05;
                                                                                                            if (c34558GbV3 != null) {
                                                                                                            }
                                                                                                        }
                                                                                                    } else {
                                                                                                        string = null;
                                                                                                        ev0A05.A01.A0h = string;
                                                                                                        c34558GbV3 = this.A05;
                                                                                                        if (c34558GbV3 != null) {
                                                                                                            if (c34558GbV3.A0D()) {
                                                                                                                C32054EyE c32054EyE4 = ev0A05.A01;
                                                                                                                c32054EyE4.A0M = c35454GsY;
                                                                                                                c32054EyE4.A0N = this.A0W;
                                                                                                                c34558GbV4 = this.A05;
                                                                                                                if (c34558GbV4 != null) {
                                                                                                                    ev0A05.A01.A0m = c34558GbV4.A05().parentSurface;
                                                                                                                    LithoView lithoView2 = this.A03;
                                                                                                                    if (lithoView2 != null) {
                                                                                                                        String string3 = AbstractC165607oQ.A09(lithoView2.A0A).getString(2132019787);
                                                                                                                        C32054EyE c32054EyE5 = ev0A05.A01;
                                                                                                                        c32054EyE5.A0a = string3;
                                                                                                                        c32054EyE5.A0b = this.A0C;
                                                                                                                        C34558GbV c34558GbV15 = this.A05;
                                                                                                                        if (c34558GbV15 != null) {
                                                                                                                            c32054EyE5.A0A = c34558GbV15.A0K;
                                                                                                                            Pj8 pj82 = c34558GbV15.A06;
                                                                                                                            if (pj82 != null) {
                                                                                                                                c32054EyE5.A03 = pj82;
                                                                                                                                C32054EyE c32054EyEA2N = ev0A05.A2N();
                                                                                                                                C24750yX.A0C(c32054EyEA2N);
                                                                                                                                return c32054EyEA2N;
                                                                                                                            }
                                                                                                                            str = "creationFlowEntrypoint";
                                                                                                                        }
                                                                                                                    }
                                                                                                                    C24750yX.A0O("contentView");
                                                                                                                }
                                                                                                            } else {
                                                                                                                C34558GbV c34558GbV16 = this.A05;
                                                                                                                if (c34558GbV16 != null) {
                                                                                                                    c35454GsY = c34558GbV16.A0Q;
                                                                                                                    C32054EyE c32054EyE42 = ev0A05.A01;
                                                                                                                    c32054EyE42.A0M = c35454GsY;
                                                                                                                    c32054EyE42.A0N = this.A0W;
                                                                                                                    c34558GbV4 = this.A05;
                                                                                                                    if (c34558GbV4 != null) {
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            C24750yX.A0O(str);
                                                                        }
                                                                        strA0l = this.A0D;
                                                                        if (strA0l == null) {
                                                                            C24750yX.A0O("title");
                                                                        }
                                                                        ev0A05.A2b(strA0l);
                                                                        c34558GbV2 = this.A05;
                                                                        if (c34558GbV2 != null) {
                                                                        }
                                                                        C24750yX.A0O(str);
                                                                    } else {
                                                                        if (c34558GbV.A05() == CLR.A05 && (context = getContext()) != null && (resources = context.getResources()) != null) {
                                                                            C34558GbV c34558GbV17 = this.A05;
                                                                            if (c34558GbV17 != null) {
                                                                                ThreadSummary threadSummary2 = c34558GbV17.A0P;
                                                                                strA0l = AbstractC93744aC.A0l(resources, threadSummary2 != null ? threadSummary2.A1s : null, 2132019883);
                                                                                if (strA0l == null) {
                                                                                }
                                                                                ev0A05.A2b(strA0l);
                                                                                c34558GbV2 = this.A05;
                                                                                if (c34558GbV2 != null) {
                                                                                }
                                                                            }
                                                                            C24750yX.A0O(str);
                                                                        }
                                                                        strA0l = this.A0D;
                                                                        if (strA0l == null) {
                                                                        }
                                                                        ev0A05.A2b(strA0l);
                                                                        c34558GbV2 = this.A05;
                                                                        if (c34558GbV2 != null) {
                                                                        }
                                                                        C24750yX.A0O(str);
                                                                    }
                                                                }
                                                            } else {
                                                                C34558GbV c34558GbV18 = this.A05;
                                                                if (c34558GbV18 != null) {
                                                                    string2 = resources4.getString(c34558GbV18.A0D() ? 2132024472 : 2132024473);
                                                                    ev0A05.A01.A0V = string2;
                                                                    ev0A05.A02.set(3);
                                                                    ev0A05.A2T(this.A0b);
                                                                    c34558GbV = this.A05;
                                                                    if (c34558GbV != null) {
                                                                    }
                                                                }
                                                                C24750yX.A0O(str);
                                                            }
                                                        } else {
                                                            C24750yX.A0O("colorScheme");
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    C24750yX.A0O("fbUserSession");
                                }
                            } else {
                                C24750yX.A0O("contentView");
                            }
                        }
                    }
                }
            }
        }
        throw C0RU.createAndThrow();
    }

    private final G51 A02(Member member, User user) {
        Resources resourcesA05;
        int i;
        String strA0j;
        if (!member.A0O) {
            C34558GbV c34558GbV = this.A05;
            if (c34558GbV == null) {
                C24750yX.A0O("viewDataModel");
                throw C0RU.createAndThrow();
            }
            c34558GbV.A0i.put(user.A17, user);
        }
        G51 g51 = new G51(ClientDataSourceIdentifier.A10, C51b.A07, A03(member), user);
        String str = member.A0C;
        C24750yX.A0C(str);
        if (str.length() != 0) {
            Name name = user.A0a;
            ArrayList arrayListA1E = AbstractC16250gj.A1E(name.A00());
            int iIntValue = AbstractC26348Cc0.A00(member).intValue();
            if (iIntValue == 1) {
                resourcesA05 = AbstractC93744aC.A05(this);
                i = 2132019876;
            } else if (iIntValue != 2) {
                strA0j = name.A00();
            } else {
                resourcesA05 = AbstractC93744aC.A05(this);
                i = 2132019877;
            }
            arrayListA1E.add(AbstractC93744aC.A0k(resourcesA05, i));
            strA0j = C18O.A0j(" \u2022 ", arrayListA1E, null);
            g51.A02 = strA0j;
            g51.A00 = member;
            return g51;
        }
        strA0j = member.A0F;
        C24750yX.A0C(strA0j);
        g51.A02 = strA0j;
        g51.A00 = member;
        return g51;
    }

    /* JADX WARN: Code restructure failed: missing block: B:71:0x0043, code lost:
    
        if (r8.A00 == com.facebook.messaging.data.communitymessaging.memberlist.model.CommunityMemberListSource.A08.value) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0047, code lost:
    
        return p000X.EL0.A0D;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x005e, code lost:
    
        if (r3 <= 10) goto L80;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final EL0 A03(Member member) {
        C34558GbV c34558GbV = this.A05;
        if (c34558GbV == null) {
            C24750yX.A0O("viewDataModel");
            throw C0RU.createAndThrow();
        }
        int iIntValue = c34558GbV.A0V.intValue();
        if (iIntValue != 5) {
            if (iIntValue == 0) {
                int i = c34558GbV.A01;
                int iA00 = AbstractC33026Fie.A00(C0RG.A00);
                long j = c34558GbV.A03;
                if (i == iA00) {
                    if (j != 1) {
                    }
                } else if (j > 10) {
                    return EL0.A0I;
                }
                return EL0.A10;
            }
            if (iIntValue == 1) {
                return ((member == null || member.A00 != CommunityMemberListSource.A0A.value) && c34558GbV.A00 != CommunityMemberListSource.A0A.value) ? EL0.A0z : EL0.A0H;
            }
            if (iIntValue != 2) {
                return EL0.A11;
            }
        }
        if (member != null) {
        }
        return EL0.A0T;
    }

    public static final String A04(C30604EVu c30604EVu) {
        int i;
        C34558GbV c34558GbV = c30604EVu.A05;
        if (c34558GbV != null) {
            if (!c34558GbV.A0p) {
                return null;
            }
            String str = c30604EVu.A0C;
            if (str != null) {
                return str;
            }
            Resources resourcesA05 = AbstractC93744aC.A05(c30604EVu);
            C34558GbV c34558GbV2 = c30604EVu.A05;
            if (c34558GbV2 != null) {
                int i2 = c34558GbV2.A01;
                if (i2 == AbstractC33026Fie.A00(C0RG.A00)) {
                    i = 2132021670;
                } else {
                    i = 2132021671;
                    if (i2 == AbstractC33026Fie.A00(C0RG.A01)) {
                        i = 2132021672;
                    }
                }
                return AbstractC93744aC.A0k(resourcesA05, i);
            }
        }
        C24750yX.A0O("viewDataModel");
        throw C0RU.createAndThrow();
    }

    public static final String A05(C30604EVu c30604EVu) {
        Editable text;
        String str;
        C34558GbV c34558GbV = c30604EVu.A05;
        if (c34558GbV == null) {
            str = "viewDataModel";
        } else {
            if (!c34558GbV.A0u) {
                return null;
            }
            LithoView lithoView = c30604EVu.A03;
            if (lithoView != null) {
                EditText editText = (EditText) JD8.A00(lithoView, "omnipicker_search_bar_tag");
                if (editText == null || (text = editText.getText()) == null) {
                    return null;
                }
                return text.toString();
            }
            str = "contentView";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    private final void A06() {
        String str;
        C34441GSb c34441GSb = (C34441GSb) C273418w.A0D(this.A0J);
        if (this.A00 == null) {
            str = "fbUserSession";
        } else {
            String str2 = this.A0B;
            if (str2 == null) {
                str2 = "";
            }
            Map map = this.A0S;
            c34441GSb.A08(str2, ECG.A17(map));
            map.clear();
            GLJ glj = this.A08;
            if (glj != null) {
                glj.A0B.clear();
                return;
            }
            str = "impressionItemAccumulator";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A07(DialogInterface.OnClickListener onClickListener, C30604EVu c30604EVu) {
        int i;
        Resources resourcesA05;
        int i2;
        String str;
        C34558GbV c34558GbV = c30604EVu.A05;
        if (c34558GbV == null) {
            str = "viewDataModel";
        } else {
            if (C2TH.A04(c34558GbV.A0P)) {
                i = 2132019043;
                resourcesA05 = AbstractC93744aC.A05(c30604EVu);
                i2 = 2132019041;
            } else {
                i = 2132019042;
                resourcesA05 = AbstractC93744aC.A05(c30604EVu);
                i2 = 2132019040;
            }
            String string = resourcesA05.getString(i2);
            C24750yX.A0F(string);
            C0M4 c0m4 = c30604EVu.A02;
            if (c0m4 == null) {
                str = "alertDialogBuilder";
            } else {
                c0m4.get();
                Context contextRequireContext = c30604EVu.requireContext();
                MigColorScheme migColorScheme = c30604EVu.A0A;
                if (migColorScheme != null) {
                    C37893Hzj c37893HzjA03 = C93784aG.A03(contextRequireContext, migColorScheme);
                    c37893HzjA03.A03(i);
                    c37893HzjA03.A0A(string);
                    c37893HzjA03.A06(onClickListener, AbstractC93744aC.A05(c30604EVu).getString(2132019044));
                    c37893HzjA03.A07(null, AbstractC93744aC.A05(c30604EVu).getString(2132019045));
                    c37893HzjA03.A00().show();
                    return;
                }
                str = "colorScheme";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    private final void A08(C34820Gfu c34820Gfu, E7N e7n) {
        ECG.A1C(getViewLifecycleOwner(), ((C27807D5h) C273418w.A0D(this.A0G)).A00, new C22732Aqe(18, c34820Gfu, this, e7n), 10);
    }

    /* JADX WARN: Removed duplicated region for block: B:145:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x01b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A09(C30604EVu c30604EVu) {
        String str;
        int size;
        C34558GbV c34558GbV;
        C34558GbV c34558GbV2;
        C34558GbV c34558GbV3;
        C34558GbV c34558GbV4 = c30604EVu.A05;
        if (c34558GbV4 == null) {
            C24750yX.A0O("viewDataModel");
        } else {
            Integer num = c34558GbV4.A0V;
            if (num != C0RG.A01 && num != C0RG.A0j) {
                return;
            }
            if (c34558GbV4.A01 == AbstractC33026Fie.A00(C0RG.A0C)) {
                C34558GbV c34558GbV5 = c30604EVu.A05;
                if (c34558GbV5 != null) {
                    ThreadKey threadKey = c34558GbV5.A0O;
                    if (threadKey == null) {
                        return;
                    }
                    AbstractC272018e.A05(67335);
                    C2B8 c2b8 = C2B8.A0M;
                    FbUserSession fbUserSession = c30604EVu.A00;
                    str = "fbUserSession";
                    if (fbUserSession != null) {
                        C2BJ c2bjA00 = C2B3.A00(c30604EVu.requireContext(), fbUserSession, c2b8);
                        C34558GbV c34558GbV6 = c30604EVu.A05;
                        if (c34558GbV6 != null) {
                            if (c34558GbV6.A0g == null) {
                                C0M4 c0m4 = c2bjA00.A03;
                                if (((C2BP) c0m4.get()).A04 == null) {
                                    EnumC32536FOm enumC32536FOm = EnumC32536FOm.A03;
                                    C34558GbV c34558GbV7 = c30604EVu.A05;
                                    if (c34558GbV7 != null) {
                                        ThreadKey threadKey2 = c34558GbV7.A0O;
                                        String.valueOf(threadKey2 != null ? AbstractC165607oQ.A12(threadKey2) : null);
                                        c2bjA00.A0D(enumC32536FOm);
                                        c34558GbV3 = c30604EVu.A05;
                                        if (c34558GbV3 != null) {
                                            c34558GbV3.A0g = ((C2BP) c0m4.get()).A04;
                                            c34558GbV2 = c30604EVu.A05;
                                            if (c34558GbV2 != null) {
                                                if (C2TH.A08(c34558GbV2.A0P)) {
                                                    C272118f.A01(100340);
                                                    FbUserSession fbUserSession2 = c30604EVu.A00;
                                                    if (fbUserSession2 != null) {
                                                        long j = threadKey.A04;
                                                        C34558GbV c34558GbV8 = c30604EVu.A05;
                                                        if (c34558GbV8 != null) {
                                                            String strA07 = c34558GbV8.A07();
                                                            C34558GbV c34558GbV9 = c30604EVu.A05;
                                                            if (c34558GbV9 != null) {
                                                                int size2 = c34558GbV9.A0T.size();
                                                                C34558GbV c34558GbV10 = c30604EVu.A05;
                                                                if (c34558GbV10 != null) {
                                                                    C30185ECc.A0A(fbUserSession2, Long.valueOf(j), strA07, null, C05A.A03(C18N.A17("search_session_id", c34558GbV10.A0g), C18N.A17("suggested_members_length", String.valueOf(size2))), 184, 1, 99, 43, 8);
                                                                    return;
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    C34558GbV c34558GbV11 = c30604EVu.A05;
                                                    if (c34558GbV11 != null) {
                                                        if (!C2TH.A07(c34558GbV11.A0P)) {
                                                            return;
                                                        }
                                                        C272118f.A01(68126);
                                                        long j2 = threadKey.A04;
                                                        C34558GbV c34558GbV12 = c30604EVu.A05;
                                                        if (c34558GbV12 != null) {
                                                            String strA072 = c34558GbV12.A07();
                                                            C34558GbV c34558GbV13 = c30604EVu.A05;
                                                            if (c34558GbV13 != null) {
                                                                int size3 = c34558GbV13.A0T.size();
                                                                C34558GbV c34558GbV14 = c30604EVu.A05;
                                                                if (c34558GbV14 != null) {
                                                                    C22369AkV.A04(CO7.A0I, Long.valueOf(j2), strA072, null, C05A.A03(AbstractC22356AkH.A1b("suggested_members_length", String.valueOf(size3), C18N.A17("search_session_id", c34558GbV14.A0g))), 123, 2, 72, 13);
                                                                    return;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    c34558GbV3 = c30604EVu.A05;
                                    if (c34558GbV3 != null) {
                                    }
                                }
                            } else {
                                c34558GbV2 = c30604EVu.A05;
                                if (c34558GbV2 != null) {
                                }
                            }
                        }
                    }
                }
                C24750yX.A0O("viewDataModel");
            } else {
                C22724AqU c22724AqUA0a = AbstractC165627oS.A0a();
                C34558GbV c34558GbV15 = c30604EVu.A05;
                str = "viewDataModel";
                if (c34558GbV15 != null) {
                    LinkedHashMap linkedHashMapA07 = C05A.A07(C18N.A17("preset_type", c34558GbV15.A0f));
                    C34558GbV c34558GbV16 = c30604EVu.A05;
                    if (c34558GbV16 != null) {
                        String str2 = "preset_list_length";
                        if (c34558GbV16.A0V == C0RG.A0j) {
                            String str3 = null;
                            int size4 = c34558GbV16.A0T.size();
                            LinkedHashMap linkedHashMapA10 = C18N.A10();
                            if (size4 == 0) {
                                int size5 = linkedHashMapA10.size();
                                Number number = (Number) linkedHashMapA10.get("MORE FRIENDS");
                                size = number != null ? number.intValue() : 0;
                                c34558GbV = c30604EVu.A05;
                                if (c34558GbV != null) {
                                    ECG.A1T("preset_list_length", linkedHashMapA07, c34558GbV.A0T.size() - size5);
                                    str2 = "non_member_friend_cnt";
                                }
                            } else {
                                C34558GbV c34558GbV17 = c30604EVu.A05;
                                if (c34558GbV17 != null) {
                                    Iterator<E> it = c34558GbV17.A0T.iterator();
                                    int i = 0;
                                    boolean z = false;
                                    while (it.hasNext()) {
                                        Member member = (Member) ((BTS) it.next()).A00;
                                        if (member.A02 != 0) {
                                            i++;
                                        } else if (z) {
                                            C18N.A1N(str3, linkedHashMapA10, i);
                                            str3 = member.A0B;
                                            i = 0;
                                        } else {
                                            z = true;
                                            str3 = member.A0B;
                                        }
                                    }
                                    if (!linkedHashMapA10.containsKey(str3)) {
                                        C18N.A1N(str3, linkedHashMapA10, i);
                                    }
                                    int size52 = linkedHashMapA10.size();
                                    Number number2 = (Number) linkedHashMapA10.get("MORE FRIENDS");
                                    if (number2 != null) {
                                    }
                                    c34558GbV = c30604EVu.A05;
                                    if (c34558GbV != null) {
                                    }
                                }
                            }
                        } else {
                            size = c34558GbV16.A0T.size();
                        }
                        ECG.A1T(str2, linkedHashMapA07, size);
                        C34558GbV c34558GbV18 = c30604EVu.A05;
                        if (c34558GbV18 != null) {
                            String strValueOf = String.valueOf(c34558GbV18.A02);
                            String str4 = c34558GbV18.A0b;
                            ThreadKey threadKey3 = c34558GbV18.A0O;
                            CommunityMessagingLoggerModel communityMessagingLoggerModel = new CommunityMessagingLoggerModel(null, null, strValueOf, str4, threadKey3 != null ? C18O.A0g(threadKey3) : null, null, null, "suggested_group_members_list", "preset_list_rendered", c34558GbV18.A05().parentSurface, null, linkedHashMapA07);
                            if (c30604EVu.A00 != null) {
                                c22724AqUA0a.A02(communityMessagingLoggerModel);
                                return;
                            }
                            str = "fbUserSession";
                        }
                    }
                }
            }
            C24750yX.A0O(str);
        }
        throw C0RU.createAndThrow();
    }

    public static final void A0A(C30604EVu c30604EVu) {
        GLJ glj = c30604EVu.A08;
        String str = "impressionItemAccumulator";
        if (glj != null) {
            ImmutableList immutableListA02 = glj.A02();
            C4GG c4ggA0m = ECI.A0m(immutableListA02);
            while (c4ggA0m.hasNext()) {
                C30244EEs c30244EEs = (C30244EEs) c4ggA0m.next();
                c30604EVu.A0S.remove(AbstractC10760Rg.A0V(c30244EEs.A0I, c30244EEs.A02));
            }
            C34441GSb c34441GSb = (C34441GSb) C273418w.A0D(c30604EVu.A0J);
            if (c30604EVu.A00 == null) {
                str = "fbUserSession";
            } else {
                String str2 = c30604EVu.A0B;
                if (str2 == null) {
                    str2 = "";
                }
                c34441GSb.A08(str2, immutableListA02);
                GLJ glj2 = c30604EVu.A08;
                if (glj2 != null) {
                    glj2.A0B.clear();
                    return;
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A0B(C30604EVu c30604EVu) {
        C1289265n c1289265n = (C1289265n) AbstractC22356AkH.A0l(c30604EVu, 68269);
        Activity activityA1Q = c30604EVu.A1Q();
        if (activityA1Q != null) {
            activityA1Q.finish();
        }
        C34558GbV c34558GbV = c30604EVu.A05;
        if (c34558GbV == null) {
            C24750yX.A0O("viewDataModel");
            throw C0RU.createAndThrow();
        }
        ThreadKey threadKey = c34558GbV.A0O;
        if (threadKey == null) {
            throw AnonymousClass001.A0O();
        }
        c1289265n.A06(threadKey, "Public channel creation");
    }

    /* JADX WARN: Removed duplicated region for block: B:236:0x006e A[PHI: r18
      0x006e: PHI (r18v1 java.lang.String) = 
      (r18v0 java.lang.String)
      (r18v0 java.lang.String)
      (r18v0 java.lang.String)
      (r18v0 java.lang.String)
      (r18v0 java.lang.String)
      (r18v0 java.lang.String)
      (r18v0 java.lang.String)
      (r18v0 java.lang.String)
      (r18v0 java.lang.String)
      (r18v0 java.lang.String)
      (r18v0 java.lang.String)
      (r18v0 java.lang.String)
      (r18v0 java.lang.String)
      (r18v0 java.lang.String)
      (r18v0 java.lang.String)
      (r18v0 java.lang.String)
      (r18v2 java.lang.String)
      (r18v3 java.lang.String)
      (r18v0 java.lang.String)
      (r18v0 java.lang.String)
      (r18v0 java.lang.String)
      (r18v0 java.lang.String)
      (r18v0 java.lang.String)
      (r18v5 java.lang.String)
     binds: [B:200:0x0006, B:208:0x001a, B:294:0x01ee, B:299:0x01ff, B:350:0x030b, B:338:0x02ac, B:316:0x0262, B:324:0x027c, B:327:0x0285, B:255:0x0116, B:262:0x014b, B:275:0x017e, B:279:0x018c, B:374:0x03bc, B:284:0x019c, B:291:0x01ae, B:271:0x016f, B:273:0x0176, B:216:0x0038, B:221:0x0048, B:240:0x0082, B:242:0x0090, B:246:0x00c1, B:235:0x006c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x02ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A0C(C30604EVu c30604EVu) {
        C34558GbV c34558GbV;
        FSz f2s;
        Boolean boolA0g;
        C34558GbV c34558GbV2;
        C34558GbV c34558GbV3;
        Resources resourcesA05;
        int i;
        LithoView lithoView;
        String str;
        ImmutableList immutableList;
        String strA0x;
        C34558GbV c34558GbV4 = c30604EVu.A05;
        String str2 = "viewDataModel";
        if (c34558GbV4 == null) {
            C24750yX.A0O(str2);
        } else {
            if (c34558GbV4.A0N == null || !c30604EVu.isAdded() || c30604EVu.getContext() == null) {
                return;
            }
            C34558GbV c34558GbV5 = c30604EVu.A05;
            if (c34558GbV5 != null) {
                if (c34558GbV5.A0s && c34558GbV5.A0q) {
                    FbUserSession fbUserSession = c30604EVu.A00;
                    if (fbUserSession != null) {
                        C52712Wn c52712Wn = (C52712Wn) C1C7.A02(null, fbUserSession, 67855);
                        C34558GbV c34558GbV6 = c30604EVu.A05;
                        if (c34558GbV6 != null) {
                            String str3 = c52712Wn.A00(57, c34558GbV6.A02) ? "include_non_members" : "exclude_non_members";
                            C34558GbV c34558GbV7 = c30604EVu.A05;
                            if (c34558GbV7 != null) {
                                if (c34558GbV7.A01 == AbstractC33026Fie.A00(C0RG.A00)) {
                                    ThreadKey threadKey = c34558GbV7.A0O;
                                    if (threadKey == null) {
                                        throw AnonymousClass001.A0O();
                                    }
                                    strA0x = AbstractC22353AkE.A0x(threadKey);
                                } else {
                                    strA0x = null;
                                }
                                LithoView lithoView2 = c30604EVu.A03;
                                if (lithoView2 != null) {
                                    FbUserSession fbUserSession2 = c30604EVu.A00;
                                    if (fbUserSession2 != null) {
                                        MigColorScheme migColorScheme = c30604EVu.A0A;
                                        if (migColorScheme != null) {
                                            String str4 = c30604EVu.A0D;
                                            if (str4 == null) {
                                                str2 = "title";
                                            } else {
                                                String str5 = c34558GbV7.A0b;
                                                String str6 = c34558GbV7.A05().parentSurface;
                                                C35244God c35244God = c30604EVu.A0b;
                                                C34558GbV c34558GbV8 = c30604EVu.A05;
                                                if (c34558GbV8 != null) {
                                                    ThreadSummary threadSummary = c34558GbV8.A0P;
                                                    boolean zA00 = c52712Wn.A00(13, c34558GbV8.A02);
                                                    C34558GbV c34558GbV9 = c30604EVu.A05;
                                                    if (c34558GbV9 != null) {
                                                        CommunityMessagingFbGroupType communityMessagingFbGroupType = c34558GbV9.A0J;
                                                        C31945EwB c31945EwB = new C31945EwB();
                                                        c31945EwB.A00 = fbUserSession2;
                                                        c31945EwB.A04 = migColorScheme;
                                                        c31945EwB.A06 = str4;
                                                        c31945EwB.A07 = str3;
                                                        c31945EwB.A05 = str5;
                                                        c31945EwB.A09 = strA0x;
                                                        c31945EwB.A08 = str6;
                                                        c31945EwB.A03 = c35244God;
                                                        c31945EwB.A02 = threadSummary;
                                                        c31945EwB.A0A = zA00;
                                                        c31945EwB.A01 = communityMessagingFbGroupType;
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        lithoView2.A11(c31945EwB);
                                                        C22724AqU c22724AqUA0S = AbstractC22357AkI.A0S(c30604EVu.A0I);
                                                        if (c30604EVu.A00 != null) {
                                                            C34558GbV c34558GbV10 = c30604EVu.A05;
                                                            if (c34558GbV10 != null) {
                                                                c22724AqUA0S.A02(new CommunityMessagingLoggerModel(null, null, String.valueOf(c34558GbV10.A02), c34558GbV10.A0b, strA0x, null, "no_members_to_invite", "direct_invite_sheet", "direct_invite_sheet_null_state", c34558GbV10.A05().parentSurface, null, null));
                                                                return;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                C24750yX.A0O("contentView");
                            }
                        }
                        C24750yX.A0O(str2);
                    }
                    C24750yX.A0O("fbUserSession");
                } else if (c34558GbV5.A0V == C0RG.A00) {
                    C27797D4s c27797D4s = c30604EVu.A0Q;
                    Map map = c34558GbV5.A0j;
                    C24750yX.A0G(map, 1);
                    SecondaryOmnipickerComponentExtras secondaryOmnipickerComponentExtras = new SecondaryOmnipickerComponentExtras();
                    secondaryOmnipickerComponentExtras.A00 = map;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c27797D4s.A02(secondaryOmnipickerComponentExtras);
                    C34558GbV c34558GbV11 = c30604EVu.A05;
                    if (c34558GbV11 != null) {
                        if (c34558GbV11.A01 == AbstractC33026Fie.A00(C0RG.A0C)) {
                            C53222Yx c53222Yx = (C53222Yx) C273418w.A0D(c30604EVu.A0K);
                            if (c30604EVu.A00 != null) {
                                ((MobileConfigUnsafeContext) C53222Yx.A00(c53222Yx)).AcD(C1DO.A09, 36318990786968396L);
                                str = "PublicChannel";
                            }
                            C24750yX.A0O("fbUserSession");
                        } else {
                            str = "CommunityMessaging";
                        }
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        Context contextRequireContext = c30604EVu.requireContext();
                        C34558GbV c34558GbV12 = c30604EVu.A05;
                        if (c34558GbV12 != null) {
                            ThreadSummary threadSummary2 = c34558GbV12.A0P;
                            if (threadSummary2 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            ThreadKey threadKey2 = c34558GbV12.A0O;
                            if (threadKey2 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            C33723FuY c33723FuY = c30604EVu.A0O;
                            String strValueOf = String.valueOf(c34558GbV12.A02);
                            String str7 = c34558GbV12.A0b;
                            String str8 = c34558GbV12.A0g;
                            String strA07 = c34558GbV12.A07();
                            MigColorScheme migColorScheme2 = c30604EVu.A0A;
                            if (migColorScheme2 != null) {
                                LithoView lithoView3 = c30604EVu.A03;
                                if (lithoView3 == null) {
                                    str2 = "contentView";
                                } else {
                                    C41681s6 c41681s6 = lithoView3.A0A;
                                    C34558GbV c34558GbV13 = c30604EVu.A05;
                                    if (c34558GbV13 != null) {
                                        CLR clrA05 = c34558GbV13.A05();
                                        C0X0 c0x0 = c30604EVu.mFragmentManager;
                                        FbUserSession fbUserSession3 = c30604EVu.A00;
                                        if (fbUserSession3 != null) {
                                            C34558GbV c34558GbV14 = c30604EVu.A05;
                                            if (c34558GbV14 != null) {
                                                if (c34558GbV14.A0F()) {
                                                    immutableList = null;
                                                } else {
                                                    C34558GbV c34558GbV15 = c30604EVu.A05;
                                                    if (c34558GbV15 != null) {
                                                        immutableList = c34558GbV15.A0R;
                                                    }
                                                }
                                                ParcelableSecondaryData parcelableSecondaryDataA01 = c27797D4s.A01();
                                                C34558GbV c34558GbV16 = c30604EVu.A05;
                                                if (c34558GbV16 != null) {
                                                    String string = c34558GbV16.A0e;
                                                    if (string == null) {
                                                        Bundle bundle = c30604EVu.mArguments;
                                                        string = bundle != null ? bundle.getString("invite_link") : null;
                                                    }
                                                    C34558GbV c34558GbV17 = c30604EVu.A05;
                                                    if (c34558GbV17 != null) {
                                                        C33662FtQ c33662FtQ = (C33662FtQ) C1Y5.A00("com_facebook_messaging_omnipicker_plugins_interfaces_secondaryomnipickercomponent_SecondaryOmnipickerComponentInterfaceSpec", str, new Object[]{contextRequireContext, c33723FuY, strValueOf, str7, str8, strA07, migColorScheme2, c41681s6, clrA05, threadSummary2, threadKey2, c0x0, fbUserSession3, immutableList, parcelableSecondaryDataA01, string, Integer.valueOf(c34558GbV17.A01), c34558GbV17.A0J});
                                                        FSw fSw = new FSw();
                                                        fSw.A00 = c33662FtQ;
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        c30604EVu.A09 = fSw;
                                                        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                                                        c34558GbV = c30604EVu.A05;
                                                        if (c34558GbV != null) {
                                                            if (!c34558GbV.A0E()) {
                                                                c30604EVu.A0J(builderA0x, AnonymousClass001.A0K());
                                                            }
                                                            C34558GbV c34558GbV18 = c30604EVu.A05;
                                                            if (c34558GbV18 != null) {
                                                                switch (c34558GbV18.A0V.intValue()) {
                                                                    case 0:
                                                                        if (c34558GbV18.A0E()) {
                                                                            builderA0x.add(new F2r(null, null, AbstractC93744aC.A0k(AbstractC93744aC.A05(c30604EVu), 2132019875)));
                                                                            boolA0g = C18N.A0g();
                                                                            c30604EVu.A0J(builderA0x, boolA0g);
                                                                        }
                                                                        if (!boolA0g.equals(true)) {
                                                                            C0K4 c0k4 = c30604EVu.A0T;
                                                                            if (c0k4.getValue() == null) {
                                                                                c34558GbV2 = c30604EVu.A05;
                                                                                if (c34558GbV2 != null) {
                                                                                    C4GG c4ggA0e = C18N.A0e(c34558GbV2.A0T);
                                                                                    while (c4ggA0e.hasNext()) {
                                                                                        BTS bts = (BTS) c4ggA0e.next();
                                                                                        builderA0x.add(new F2s(c30604EVu.A02((Member) bts.A00, (User) bts.A01)));
                                                                                    }
                                                                                    lithoView = c30604EVu.A03;
                                                                                    if (lithoView != null) {
                                                                                        lithoView.A11(c30604EVu.A01(AbstractC93734aB.A0y(new C31751Eru(C1C4.A01(builderA0x), 1))));
                                                                                        return;
                                                                                    }
                                                                                    C24750yX.A0O("contentView");
                                                                                    break;
                                                                                }
                                                                            } else {
                                                                                String str9 = (String) c0k4.getValue();
                                                                                if (str9 == null) {
                                                                                    throw AnonymousClass001.A0O();
                                                                                }
                                                                                String str10 = null;
                                                                                C34558GbV c34558GbV19 = c30604EVu.A05;
                                                                                if (c34558GbV19 != null) {
                                                                                    Integer num = c34558GbV19.A0V;
                                                                                    if (num == C0RG.A01 || num == C0RG.A0j || num == C0RG.A0C) {
                                                                                        C34441GSb c34441GSb = (C34441GSb) C273418w.A0D(c30604EVu.A0J);
                                                                                        C34558GbV c34558GbV20 = c30604EVu.A05;
                                                                                        if (c34558GbV20 != null) {
                                                                                            c34441GSb.A07(c34558GbV20.A0V);
                                                                                            c34558GbV3 = c30604EVu.A05;
                                                                                            if (c34558GbV3 != null) {
                                                                                                int iIntValue = c34558GbV3.A0W.intValue();
                                                                                                if (iIntValue != 1) {
                                                                                                    if (iIntValue == 2) {
                                                                                                        resourcesA05 = AbstractC93744aC.A05(c30604EVu);
                                                                                                        i = 2132019887;
                                                                                                    }
                                                                                                    builderA0x.add(new F2r(c30604EVu.A0F, str10, str9));
                                                                                                    c34558GbV2 = c30604EVu.A05;
                                                                                                    if (c34558GbV2 != null) {
                                                                                                    }
                                                                                                } else {
                                                                                                    resourcesA05 = AbstractC93744aC.A05(c30604EVu);
                                                                                                    i = 2132019891;
                                                                                                }
                                                                                                String string2 = resourcesA05.getString(i);
                                                                                                if (string2 != null) {
                                                                                                    str10 = string2;
                                                                                                }
                                                                                                builderA0x.add(new F2r(c30604EVu.A0F, str10, str9));
                                                                                                c34558GbV2 = c30604EVu.A05;
                                                                                                if (c34558GbV2 != null) {
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    } else {
                                                                                        c34558GbV3 = c30604EVu.A05;
                                                                                        if (c34558GbV3 != null) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 1:
                                                                    case 2:
                                                                    case 3:
                                                                    case 4:
                                                                        boolA0g = true;
                                                                        if (!boolA0g.equals(true)) {
                                                                        }
                                                                        break;
                                                                    case 5:
                                                                        if (c34558GbV18.A01 != AbstractC33026Fie.A00(C0RG.A01)) {
                                                                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                                                                            C4GG c4ggA0e2 = C18N.A0e(c34558GbV18.A0T);
                                                                            while (c4ggA0e2.hasNext()) {
                                                                                BTS bts2 = (BTS) c4ggA0e2.next();
                                                                                Member member = (Member) bts2.A00;
                                                                                if (member.A02 == 0) {
                                                                                    if (arrayListA0t.size() > 1) {
                                                                                        builderA0x.addAll(arrayListA0t);
                                                                                    }
                                                                                    arrayListA0t.clear();
                                                                                    String str11 = member.A0B;
                                                                                    C24750yX.A0C(str11);
                                                                                    f2s = new F2r(new ViewOnClickListenerC34508Gag(bts2, c30604EVu, 13), AbstractC93744aC.A05(c30604EVu).getString(2132019886), str11);
                                                                                } else {
                                                                                    f2s = new F2s(c30604EVu.A02(member, (User) bts2.A01));
                                                                                }
                                                                                arrayListA0t.add(f2s);
                                                                            }
                                                                            if (arrayListA0t.size() > 1) {
                                                                                builderA0x.addAll(arrayListA0t);
                                                                                arrayListA0t.clear();
                                                                            }
                                                                        } else if (c34558GbV18.A0T.size() != 0) {
                                                                            builderA0x.add(new F2r(null, null, AbstractC93744aC.A0k(AbstractC93744aC.A05(c30604EVu), 2132035663)));
                                                                            C34558GbV c34558GbV21 = c30604EVu.A05;
                                                                            if (c34558GbV21 != null) {
                                                                                C4GG c4ggA0e3 = C18N.A0e(c34558GbV21.A0T);
                                                                                while (c4ggA0e3.hasNext()) {
                                                                                    BTS bts3 = (BTS) c4ggA0e3.next();
                                                                                    builderA0x.add(new F2s(c30604EVu.A02((Member) bts3.A00, (User) bts3.A01)));
                                                                                }
                                                                            }
                                                                        }
                                                                        LithoView lithoView4 = c30604EVu.A03;
                                                                        if (lithoView4 != null) {
                                                                            lithoView4.A11(c30604EVu.A01(AbstractC93734aB.A0y(new C31751Eru(C1C4.A01(builderA0x), 1))));
                                                                        }
                                                                        C24750yX.A0O("contentView");
                                                                        break;
                                                                    default:
                                                                        lithoView = c30604EVu.A03;
                                                                        if (lithoView != null) {
                                                                        }
                                                                        C24750yX.A0O("contentView");
                                                                        break;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        C24750yX.A0O("fbUserSession");
                                    }
                                }
                            } else {
                                str2 = "colorScheme";
                            }
                        }
                        C24750yX.A0O(str2);
                    }
                } else {
                    ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
                    c34558GbV = c30604EVu.A05;
                    if (c34558GbV != null) {
                    }
                    C24750yX.A0O(str2);
                }
            }
        }
        throw C0RU.createAndThrow();
    }

    public static final void A0D(C30604EVu c30604EVu) {
        C34558GbV c34558GbV;
        Integer num;
        if (C24750yX.areEqual(c30604EVu.mTag, "OmnipickerInviteToChannelFragment_see_more_bulk_invite")) {
            c34558GbV = c30604EVu.A05;
            if (c34558GbV != null) {
                num = C0RG.A0j;
                C24750yX.A0G(num, 0);
                c34558GbV.A0V = num;
                return;
            }
            C24750yX.A0O("viewDataModel");
            throw C0RU.createAndThrow();
        }
        if (C24750yX.areEqual(c30604EVu.mTag, "OmnipickerInviteToChannelFragment_bulk_invite") || C24750yX.areEqual(c30604EVu.mTag, "OmnipickerInviteToChannelFragment_fb_preset_invite_flow")) {
            c34558GbV = c30604EVu.A05;
            if (c34558GbV != null) {
                num = C0RG.A00;
                C24750yX.A0G(num, 0);
                c34558GbV.A0V = num;
                return;
            }
            C24750yX.A0O("viewDataModel");
            throw C0RU.createAndThrow();
        }
    }

    public static final void A0E(C30604EVu c30604EVu, InterfaceC36423HSd interfaceC36423HSd, User user, int i, int i2) {
        String str;
        C34558GbV c34558GbV = c30604EVu.A05;
        if (c34558GbV == null) {
            str = "viewDataModel";
        } else {
            boolean zA0H = c34558GbV.A0H(null, user);
            C34441GSb c34441GSb = (C34441GSb) C273418w.A0D(c30604EVu.A0J);
            if (!zA0H) {
                c34441GSb.A08.remove(ECF.A1H(user));
                return;
            }
            String strA1H = ECF.A1H(user);
            String str2 = c30604EVu.A0B;
            if (str2 == null) {
                str2 = "";
            }
            c34441GSb.A06(interfaceC36423HSd, strA1H, str2, i, i2);
            GLJ glj = c30604EVu.A08;
            str = "impressionItemAccumulator";
            if (glj != null) {
                glj.A03(false);
                if (!C24750yX.areEqual(c30604EVu.mTag, "OmnipickerInviteToChannelFragment_invite")) {
                    return;
                }
                GLJ glj2 = c30604EVu.A08;
                if (glj2 != null) {
                    C4GG c4ggA0e = C18N.A0e(glj2.A02());
                    while (c4ggA0e.hasNext()) {
                        C30244EEs.A00(c30604EVu, c4ggA0e);
                    }
                    c30604EVu.A06();
                    return;
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0031, code lost:
    
        if (r1 == null) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A0F(C30604EVu c30604EVu, InterfaceC36423HSd interfaceC36423HSd, User user, int i, int i2) {
        A0E(c30604EVu, interfaceC36423HSd, user, i, i2);
        C34558GbV c34558GbV = c30604EVu.A05;
        if (c34558GbV != null) {
            Integer num = c34558GbV.A0V;
            Integer num2 = C0RG.A01;
            if (num == num2 || (c34558GbV.A01 == AbstractC33026Fie.A00(num2) && num == C0RG.A0j)) {
                boolean zA0G = c34558GbV.A0G();
                C34558GbV c34558GbV2 = c30604EVu.A05;
                if (zA0G) {
                    if (c34558GbV2 != null) {
                        num2 = C0RG.A0C;
                        C24750yX.A0G(num2, 0);
                        c34558GbV2.A0W = num2;
                    }
                }
            }
            A0C(c30604EVu);
            return;
        }
        C24750yX.A0O("viewDataModel");
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A0G(C30604EVu c30604EVu, String str, List list, long j) {
        C34558GbV c34558GbV;
        C34558GbV c34558GbV2;
        AbstractC272018e.A05(67335);
        C2B8 c2b8 = C2B8.A0M;
        FbUserSession fbUserSession = c30604EVu.A00;
        if (fbUserSession != null) {
            C2BJ c2bjA00 = C2B3.A00(c30604EVu.requireContext(), fbUserSession, c2b8);
            C34558GbV c34558GbV3 = c30604EVu.A05;
            if (c34558GbV3 != null) {
                if (c34558GbV3.A0g == null) {
                    C0M4 c0m4 = c2bjA00.A03;
                    if (((C2BP) c0m4.get()).A04 == null) {
                        EnumC32536FOm enumC32536FOm = EnumC32536FOm.A03;
                        C34558GbV c34558GbV4 = c30604EVu.A05;
                        if (c34558GbV4 != null) {
                            ThreadKey threadKey = c34558GbV4.A0O;
                            String.valueOf(threadKey != null ? AbstractC165607oQ.A12(threadKey) : null);
                            c2bjA00.A0D(enumC32536FOm);
                            c34558GbV2 = c30604EVu.A05;
                            if (c34558GbV2 != null) {
                                c34558GbV2.A0g = ((C2BP) c0m4.get()).A04;
                                c34558GbV = c30604EVu.A05;
                                if (c34558GbV != null) {
                                    if (C2TH.A08(c34558GbV.A0P)) {
                                        C272118f.A01(100340);
                                        FbUserSession fbUserSession2 = c30604EVu.A00;
                                        if (fbUserSession2 != null) {
                                            C34558GbV c34558GbV5 = c30604EVu.A05;
                                            if (c34558GbV5 != null) {
                                                String str2 = c34558GbV5.A05().parentSurface;
                                                C34558GbV c34558GbV6 = c30604EVu.A05;
                                                if (c34558GbV6 != null) {
                                                    String strA07 = c34558GbV6.A07();
                                                    C34558GbV c34558GbV7 = c30604EVu.A05;
                                                    if (c34558GbV7 != null) {
                                                        String str3 = c34558GbV7.A0g;
                                                        C24750yX.A0G(str2, 2);
                                                        C30185ECc.A0A(fbUserSession2, Long.valueOf(j), strA07, list, C05A.A03(str == null ? AbstractC93754aD.A1b("search_session_id", str3) : AbstractC22356AkH.A1b("search_session_id", str3, C18N.A17("preset_type", str))), 169, 2, 62, C30185ECc.A01(str2), 8);
                                                        return;
                                                    }
                                                }
                                            }
                                        }
                                        C24750yX.A0O("fbUserSession");
                                    } else {
                                        C34558GbV c34558GbV8 = c30604EVu.A05;
                                        if (c34558GbV8 != null) {
                                            if (!C2TH.A07(c34558GbV8.A0P)) {
                                                return;
                                            }
                                            C272118f.A01(68126);
                                            if (c30604EVu.A00 != null) {
                                                C34558GbV c34558GbV9 = c30604EVu.A05;
                                                if (c34558GbV9 != null) {
                                                    String str4 = c34558GbV9.A05().parentSurface;
                                                    C34558GbV c34558GbV10 = c30604EVu.A05;
                                                    if (c34558GbV10 != null) {
                                                        String strA072 = c34558GbV10.A07();
                                                        C34558GbV c34558GbV11 = c30604EVu.A05;
                                                        if (c34558GbV11 != null) {
                                                            String str5 = c34558GbV11.A0g;
                                                            C24750yX.A0G(str4, 2);
                                                            C22369AkV.A04(CO7.A0F, Long.valueOf(j), strA072, list, C05A.A03(str == null ? AbstractC93754aD.A1b("search_session_id", str5) : AbstractC22356AkH.A1b("search_session_id", str5, C18N.A17("preset_type", str))), 100, 1, 17, C118315hS.A02(str4));
                                                            return;
                                                        }
                                                    }
                                                }
                                            }
                                            C24750yX.A0O("fbUserSession");
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        c34558GbV2 = c30604EVu.A05;
                        if (c34558GbV2 != null) {
                        }
                    }
                } else {
                    c34558GbV = c30604EVu.A05;
                    if (c34558GbV != null) {
                    }
                }
            }
            C24750yX.A0O("viewDataModel");
        } else {
            C24750yX.A0O("fbUserSession");
        }
        throw C0RU.createAndThrow();
    }

    public static final void A0H(C30604EVu c30604EVu, String str, boolean z) {
        C0M4 c0m4;
        QuickPerformanceLogger quickPerformanceLoggerA00;
        int i;
        C27801Bb c27801BbA0U = ECF.A0U(c30604EVu.requireContext(), 68269);
        if (A0N(c30604EVu) && (!C24750yX.areEqual(str, "OmnipickerInviteToChannelFragment_bulk_invite") || (C24750yX.areEqual(str, "OmnipickerInviteToChannelFragment_bulk_invite") && !z))) {
            A0B(c30604EVu);
            return;
        }
        C34558GbV c34558GbV = c30604EVu.A05;
        if (c34558GbV != null) {
            CLR clrA05 = c34558GbV.A05();
            CLR clr = CLR.A0C;
            String strA00 = AbstractC22351AkC.A00(266);
            if (clrA05 != clr) {
                InterfaceC875145m interfaceC875145m = c30604EVu.A01;
                if (interfaceC875145m == null || !interfaceC875145m.Baj()) {
                    return;
                }
                if (!z || C24750yX.areEqual(str, "OmnipickerInviteToChannelFragment_invite")) {
                    C34558GbV c34558GbV2 = c30604EVu.A05;
                    if (c34558GbV2 != null) {
                        if (c34558GbV2.A05() == CLR.A0D) {
                            C34558GbV c34558GbV3 = c30604EVu.A05;
                            if (c34558GbV3 != null) {
                                if (c34558GbV3.A01 == AbstractC33026Fie.A00(C0RG.A00)) {
                                    C1289265n c1289265n = (C1289265n) c27801BbA0U.get();
                                    C34558GbV c34558GbV4 = c30604EVu.A05;
                                    if (c34558GbV4 != null) {
                                        ThreadKey threadKey = c34558GbV4.A0O;
                                        if (threadKey == null) {
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                        c1289265n.A05(threadKey, null, EnumC28021Bz.A0a, strA00);
                                    }
                                }
                            }
                        }
                    }
                }
                if (str != null && str.length() != 0) {
                    if (str.equals("OmnipickerInviteToChannelFragment_invite")) {
                        c0m4 = c30604EVu.A0H.A00;
                        C27743D2e c27743D2e = (C27743D2e) c0m4.get();
                        if (c30604EVu.A00 != null) {
                            if (C27743D2e.A00(c27743D2e).isMarkerOn(833031685)) {
                                C27743D2e.A00((C27743D2e) c0m4.get()).markerEnd(833031685, (short) 4);
                            }
                            C27743D2e c27743D2e2 = (C27743D2e) c0m4.get();
                            if (c30604EVu.A00 != null) {
                                quickPerformanceLoggerA00 = C27743D2e.A00(c27743D2e2);
                                i = 833037423;
                            }
                        }
                        C24750yX.A0O("fbUserSession");
                        throw C0RU.createAndThrow();
                    }
                    if (str.equals("OmnipickerInviteToChannelFragment_see_more_bulk_invite")) {
                        c0m4 = c30604EVu.A0H.A00;
                        quickPerformanceLoggerA00 = C27743D2e.A00((C27743D2e) c0m4.get());
                        i = 833036237;
                    }
                    if (quickPerformanceLoggerA00.isMarkerOn(i)) {
                        C27743D2e c27743D2e3 = (C27743D2e) c0m4.get();
                        if (c30604EVu.A00 != null) {
                            C27743D2e.A00(c27743D2e3).markerEnd(i, (short) 4);
                        }
                        C24750yX.A0O("fbUserSession");
                        throw C0RU.createAndThrow();
                    }
                }
                InterfaceC875145m interfaceC875145m2 = c30604EVu.A01;
                if (interfaceC875145m2 != null) {
                    if (str == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    interfaceC875145m2.Coh(str);
                    return;
                }
                return;
            }
            Activity activityA1Q = c30604EVu.A1Q();
            if (activityA1Q != null) {
                activityA1Q.finish();
            }
            C1289265n c1289265n2 = (C1289265n) c27801BbA0U.get();
            C34558GbV c34558GbV5 = c30604EVu.A05;
            if (c34558GbV5 != null) {
                ThreadKey threadKey2 = c34558GbV5.A0O;
                if (threadKey2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c1289265n2.A05(threadKey2, null, EnumC28021Bz.A0a, strA00);
                return;
            }
        }
        C24750yX.A0O("viewDataModel");
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0071 A[PHI: r2
      0x0071: PHI (r2v1 java.lang.String) = (r2v0 java.lang.String), (r2v0 java.lang.String), (r2v5 java.lang.String), (r2v6 java.lang.String) binds: [B:89:0x0006, B:91:0x000e, B:132:0x00dd, B:106:0x006f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A0I(C30604EVu c30604EVu, boolean z) {
        List listA0m;
        List listA08;
        GLJ glj = c30604EVu.A08;
        String str = "impressionItemAccumulator";
        if (glj != null) {
            glj.A03(false);
            GLJ glj2 = c30604EVu.A08;
            if (glj2 != null) {
                C4GG c4ggA0e = C18N.A0e(glj2.A02());
                while (c4ggA0e.hasNext()) {
                    C30244EEs.A00(c30604EVu, c4ggA0e);
                }
                c30604EVu.A06();
                if (z) {
                    C34441GSb c34441GSb = (C34441GSb) C273418w.A0D(c30604EVu.A0J);
                    if (c30604EVu.A00 != null) {
                    }
                    C24750yX.A0O(str);
                } else {
                    C22724AqU c22724AqUA0S = AbstractC22357AkI.A0S(c30604EVu.A0I);
                    C34558GbV c34558GbV = c30604EVu.A05;
                    if (c34558GbV != null) {
                        c22724AqUA0S.A03(new CommunityMessagingLoggerModel(null, null, String.valueOf(c34558GbV.A02), c34558GbV.A0b, null, null, "dismiss", c34558GbV.A01 == AbstractC33026Fie.A00(C0RG.A00) ? "direct_invite_sheet" : "community_direct_invite_sheet", null, c34558GbV.A05().parentSurface, null, null));
                        C34441GSb c34441GSb2 = (C34441GSb) C273418w.A0D(c30604EVu.A0J);
                        if (c30604EVu.A00 != null) {
                            str = "fbUserSession";
                        } else {
                            C273418w.A0G(c30604EVu.A0I);
                            C34558GbV c34558GbV2 = c30604EVu.A05;
                            if (c34558GbV2 != null) {
                                CO8 co8A00 = C22724AqU.A00(c34558GbV2.A05().parentSurface);
                                if (co8A00 == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                if (C24750yX.areEqual(c30604EVu.mTag, "OmnipickerInviteToChannelFragment_bulk_invite")) {
                                    listA0m = C17700kr.A00;
                                } else {
                                    C34558GbV c34558GbV3 = c30604EVu.A05;
                                    if (c34558GbV3 != null) {
                                        listA0m = AbstractC12100Xa.A0m(c34558GbV3.A0m.keySet());
                                    }
                                }
                                if (C24750yX.areEqual(c30604EVu.mTag, "OmnipickerInviteToChannelFragment_invite") || C24750yX.areEqual(c30604EVu.mTag, "OmnipickerInviteToChannelFragment_fb_preset_invite_flow")) {
                                    listA08 = C17700kr.A00;
                                } else {
                                    C34558GbV c34558GbV4 = c30604EVu.A05;
                                    if (c34558GbV4 != null) {
                                        listA08 = c34558GbV4.A08();
                                    }
                                }
                                EL0 el0A03 = c30604EVu.A03(null);
                                if (c34441GSb2.A05 == null || c34441GSb2.A02 == null) {
                                    C18960nH.A0E("CommunityMessagingSearchSpecificLogger", "searchSessionId or groupId was not initialized!");
                                    return;
                                }
                                C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c34441GSb2.A07), C18M.A00(2065));
                                if (!c62112rgA0A.isSampled()) {
                                    return;
                                }
                                String str2 = c34441GSb2.A05;
                                if (str2 != null) {
                                    c62112rgA0A.A7f("search_session_id", str2);
                                    c62112rgA0A.A5q(z ? C4SM.SEND_INVITE : C4SM.ABANDON, AbstractC93724aA.A00(146));
                                    C34441GSb.A03(c62112rgA0A, c34441GSb2);
                                    int i = c34441GSb2.A00;
                                    if (i != Integer.MIN_VALUE) {
                                        C62112rg.A07(c62112rgA0A, "surface", i);
                                    } else {
                                        c62112rgA0A.A7f("surface", null);
                                    }
                                    c62112rgA0A.A5q(co8A00, "parent_surface");
                                    if (z) {
                                        if (!listA0m.isEmpty()) {
                                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                                            Iterator it = listA0m.iterator();
                                            while (it.hasNext()) {
                                                C18N.A1R(arrayListA0t, Long.parseLong(AnonymousClass001.A0h(it)));
                                            }
                                            c62112rgA0A.A7u("recipient_ids", arrayListA0t);
                                        }
                                        if (!listA08.isEmpty()) {
                                            c62112rgA0A.A7u("excluded_ids", listA08);
                                        }
                                    }
                                    c62112rgA0A.A7f("suggested_group_name", C34441GSb.A02(c34441GSb2));
                                    int iA01 = C34441GSb.A01(el0A03);
                                    if (iA01 != Integer.MIN_VALUE) {
                                        C62112rg.A07(c62112rgA0A, "ui_section", iA01);
                                    } else {
                                        c62112rgA0A.A7f("ui_section", null);
                                    }
                                    c62112rgA0A.Beo();
                                    return;
                                }
                                str = "searchSessionId";
                            }
                        }
                        C24750yX.A0O(str);
                    }
                    C24750yX.A0O("viewDataModel");
                }
            } else {
                C24750yX.A0O(str);
            }
        }
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A0J(ImmutableList.Builder builder, Boolean bool) throws Resources.NotFoundException {
        C34558GbV c34558GbV;
        if (bool.equals(true)) {
            C34558GbV c34558GbV2 = this.A05;
            if (c34558GbV2 != null) {
                if (!c34558GbV2.A0S.isEmpty()) {
                    C34558GbV c34558GbV3 = this.A05;
                    if (c34558GbV3 != null) {
                        String string = AbstractC93744aC.A05(this).getString(c34558GbV3.A0V == C0RG.A0u ? 2132019889 : 2132019890);
                        C24750yX.A0F(string);
                        ViewOnClickListenerC34510Gai viewOnClickListenerC34510GaiA00 = null;
                        String string2 = null;
                        C24750yX.A0G(string, 1);
                        C34558GbV c34558GbV4 = this.A05;
                        if (c34558GbV4 != null) {
                            Integer num = c34558GbV4.A0V;
                            if (num == C0RG.A00 || num == C0RG.A0j) {
                                string2 = AbstractC93744aC.A05(this).getString(2132019886);
                                viewOnClickListenerC34510GaiA00 = ViewOnClickListenerC34510Gai.A00(this, 16);
                            }
                            builder.add((Object) new F2r(viewOnClickListenerC34510GaiA00, string2, string));
                            c34558GbV = this.A05;
                            if (c34558GbV != null) {
                            }
                        }
                    }
                }
            }
        } else {
            c34558GbV = this.A05;
            if (c34558GbV != null) {
                C4GG c4ggA0e = C18N.A0e(c34558GbV.A0S);
                while (c4ggA0e.hasNext()) {
                    ThreadSummary threadSummaryA0M = C18N.A0M(c4ggA0e);
                    C24750yX.A0F(threadSummaryA0M);
                    builder.add((Object) new F2q(null, threadSummaryA0M, ClientDataSourceIdentifier.A10, C51b.A0F, EL0.A0M));
                }
                return;
            }
        }
        C24750yX.A0O("viewDataModel");
        throw C0RU.createAndThrow();
    }

    private final boolean A0K() {
        if (AbstractC93744aC.A1S(this)) {
            return false;
        }
        C34558GbV c34558GbV = this.A05;
        if (c34558GbV == null) {
            C24750yX.A0O("viewDataModel");
            throw C0RU.createAndThrow();
        }
        Integer num = c34558GbV.A0V;
        return (num == C0RG.A01 || num == C0RG.A0C || num == C0RG.A0u) ? false : true;
    }

    public static final boolean A0L(E7N e7n, C30604EVu c30604EVu) {
        C34558GbV c34558GbV = c30604EVu.A05;
        if (c34558GbV == null) {
            C24750yX.A0O("viewDataModel");
            throw C0RU.createAndThrow();
        }
        if (c34558GbV.A05() != CLR.A06 || c30604EVu.A04 == null || ((C27807D5h) C273418w.A0D(c30604EVu.A0G)).A02().A00 != ChannelCreationRequestStatus.A03) {
            return false;
        }
        c30604EVu.A08(((GDQ) AbstractC165617oR.A0l(c30604EVu, 82473)).A03(c30604EVu.requireContext(), c30604EVu.requireContext().getString(2132019857)), e7n);
        return true;
    }

    public static final boolean A0M(C30604EVu c30604EVu) {
        C34558GbV c34558GbV = c30604EVu.A05;
        if (c34558GbV != null) {
            if (!c34558GbV.A0u) {
                if (!c34558GbV.A0G()) {
                    A07(GUS.A00(c30604EVu, 12), c30604EVu);
                    return true;
                }
                if (C24750yX.areEqual(c30604EVu.mTag, "OmnipickerInviteToChannelFragment_invite")) {
                    A0I(c30604EVu, false);
                    C34558GbV c34558GbV2 = c30604EVu.A05;
                    if (c34558GbV2 != null) {
                        c34558GbV2.A09();
                        if (A0N(c30604EVu)) {
                            A0B(c30604EVu);
                        }
                        return false;
                    }
                } else {
                    A0A(c30604EVu);
                    A09(c30604EVu);
                    A0D(c30604EVu);
                    C34441GSb c34441GSb = (C34441GSb) C273418w.A0D(c30604EVu.A0J);
                    C34558GbV c34558GbV3 = c30604EVu.A05;
                    if (c34558GbV3 != null) {
                        c34441GSb.A07(c34558GbV3.A0V);
                        return false;
                    }
                }
            }
            return true;
        }
        C24750yX.A0O("viewDataModel");
        throw C0RU.createAndThrow();
    }

    public static final boolean A0N(C30604EVu c30604EVu) {
        C34558GbV c34558GbV = c30604EVu.A05;
        if (c34558GbV != null) {
            return c34558GbV.A01 == AbstractC33026Fie.A00(C0RG.A0C) && c34558GbV.A05() == CLR.A0D;
        }
        C24750yX.A0O("viewDataModel");
        throw C0RU.createAndThrow();
    }

    public static final boolean A0O(C30604EVu c30604EVu) {
        C34558GbV c34558GbV = c30604EVu.A05;
        String str = "viewDataModel";
        if (c34558GbV != null) {
            if (c34558GbV.A05() != CLR.A06) {
                return false;
            }
            C33725Fua c33725Fua = (C33725Fua) AbstractC272018e.A05(99872);
            FbUserSession fbUserSession = c30604EVu.A00;
            if (fbUserSession == null) {
                str = "fbUserSession";
            } else {
                Context contextRequireContext = c30604EVu.requireContext();
                C34558GbV c34558GbV2 = c30604EVu.A05;
                if (c34558GbV2 != null) {
                    String strValueOf = String.valueOf(c34558GbV2.A02);
                    String str2 = c34558GbV2.A0b;
                    if (str2 == null) {
                        str2 = ConstantsKt.CAMERA_ID_FRONT;
                    }
                    Intent intentA08 = ((C122035or) C272118f.A01(98402)).A08(strValueOf, str2, null);
                    ((GA2) C273418w.A0D(c33725Fua.A00)).A00(fbUserSession, EnumC35341fo.A0A, str2, AbstractC22351AkC.A00(138));
                    AbstractC22359AkK.A16(contextRequireContext, intentA08);
                    A0H(c30604EVu, c30604EVu.mTag, false);
                    return true;
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0084  */
    @Override // p000X.AbstractC883449r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A16() {
        C34558GbV c34558GbV;
        C34558GbV c34558GbV2 = this.A05;
        String str = "viewDataModel";
        if (c34558GbV2 != null) {
            HK6 hk6 = new HK6(this);
            ThreadSummary threadSummary = c34558GbV2.A0P;
            if (threadSummary != null) {
                hk6.invoke(threadSummary);
            } else {
                ThreadKey threadKey = c34558GbV2.A0O;
                if (threadKey != null) {
                    LifecycleOwner viewLifecycleOwner = c34558GbV2.A05;
                    LiveData liveDataAU7 = ((E9N) C273418w.A0D(c34558GbV2.A0H)).AU7(threadKey);
                    C29971E3m c29971E3m = new C29971E3m(33, hk6, c34558GbV2);
                    boolean zA0V = C24750yX.A0V(viewLifecycleOwner, liveDataAU7);
                    if (viewLifecycleOwner instanceof Fragment) {
                        viewLifecycleOwner = ((Fragment) viewLifecycleOwner).getViewLifecycleOwner();
                    }
                    C24750yX.A0F(viewLifecycleOwner);
                    liveDataAU7.observe(viewLifecycleOwner, new C34559GbW(liveDataAU7, c29971E3m, zA0V ? 1 : 0));
                }
            }
            if (getActivity() != null && A0K()) {
                C0K4 c0k4 = this.A0U;
                ECG.A1C(getViewLifecycleOwner(), ((C30460EOi) c0k4.getValue()).A00, new C29961E3c(this, 36), 10);
                ECG.A1C(getViewLifecycleOwner(), ((C30460EOi) c0k4.getValue()).A01, new C29961E3c(this, 37), 10);
            }
            this.mFragmentManager.A1M(new C34550GbN(this, 0), getViewLifecycleOwner(), "realtime_request_key");
            ChannelCreationViewState channelCreationViewState = this.A04;
            if (channelCreationViewState != null) {
                C27807D5h c27807D5h = (C27807D5h) C273418w.A0D(this.A0G);
                FbUserSession fbUserSession = this.A00;
                if (fbUserSession == null) {
                    str = "fbUserSession";
                } else {
                    c27807D5h.A04(fbUserSession, channelCreationViewState);
                    A08(null, null);
                    c34558GbV = this.A05;
                    if (c34558GbV != null) {
                        if (c34558GbV.A05() != CLR.A06) {
                            return;
                        }
                        C34558GbV c34558GbV3 = this.A05;
                        if (c34558GbV3 != null) {
                            c34558GbV3.A0Z = this.A0E;
                            return;
                        }
                    }
                }
            } else {
                c34558GbV = this.A05;
                if (c34558GbV != null) {
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1A() {
        super.onResume();
        A0C(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:220:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0303 A[PHI: r0
      0x0303: PHI (r0v127 java.lang.String) = (r0v126 java.lang.String), (r0v143 java.lang.String) binds: [B:225:0x02db, B:235:0x02ff] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:238:0x031f  */
    @Override // p000X.C62082rd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1S(Bundle bundle) throws Resources.NotFoundException {
        String str;
        Integer num;
        Integer num2;
        Pj8 pj8;
        C34558GbV c34558GbV;
        QuickPerformanceLogger quickPerformanceLoggerA00;
        int i;
        String string;
        ArrayList parcelableArrayList;
        int i2;
        this.A00 = C18P.A0L(this);
        if (bundle == null) {
            bundle = requireArguments();
        }
        this.A02 = AbstractC22354AkF.A0O();
        this.A06 = (GCU) AbstractC272018e.A05(99870);
        this.A07 = (G9M) AbstractC272018e.A05(99871);
        C273418w.A0G(this.A0L);
        Context contextRequireContext = requireContext();
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            str = "fbUserSession";
        } else {
            C34558GbV c34558GbV2 = new C34558GbV();
            c34558GbV2.A04 = contextRequireContext;
            c34558GbV2.A05 = this;
            c34558GbV2.A07 = fbUserSession;
            c34558GbV2.A0H = C273518x.A00(65894);
            c34558GbV2.A0B = C273318u.A01(contextRequireContext, 100101);
            c34558GbV2.A0E = C273318u.A01(contextRequireContext, 488);
            c34558GbV2.A0D = C273318u.A01(contextRequireContext, 147732);
            c34558GbV2.A0C = AbstractC22354AkF.A0A();
            c34558GbV2.A0A = C273318u.A01(contextRequireContext, 83048);
            c34558GbV2.A0F = C273518x.A00(67843);
            c34558GbV2.A0G = C273518x.A00(100340);
            c34558GbV2.A08 = AbstractC22354AkF.A0I();
            c34558GbV2.A09 = C273518x.A00(83065);
            c34558GbV2.A0f = "";
            c34558GbV2.A0c = "";
            Integer num3 = C0RG.A00;
            c34558GbV2.A0V = num3;
            c34558GbV2.A00 = CommunityMemberListSource.A0I.value;
            c34558GbV2.A0U = num3;
            c34558GbV2.A0W = num3;
            c34558GbV2.A01 = AbstractC33026Fie.A00(num3);
            c34558GbV2.A0S = C18N.A0c();
            c34558GbV2.A0T = C18N.A0c();
            c34558GbV2.A0m = C18N.A10();
            c34558GbV2.A0i = C18N.A10();
            c34558GbV2.A0l = C18N.A10();
            c34558GbV2.A0n = C18N.A10();
            c34558GbV2.A0k = C18N.A10();
            c34558GbV2.A0j = C18N.A10();
            c34558GbV2.A0o = AnonymousClass016.A01(new C29673DwS(c34558GbV2, 32));
            c34558GbV2.A0Y = new H9h(c34558GbV2);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A05 = c34558GbV2;
            str = "viewDataModel";
            c34558GbV2.A05.getLifecycle().addObserver(c34558GbV2);
            c34558GbV2.A0O = AbstractC22355AkG.A0T(bundle);
            c34558GbV2.A0b = bundle.getString("group_id");
            String string2 = bundle.getString("fragment_layout_mode");
            if (string2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (string2.equals("INVITE_FLOW")) {
                num = num3;
            } else if (string2.equals("BULK_INVITE_FLOW")) {
                num = C0RG.A01;
            } else if (string2.equals("BULK_INVITE_FLOW_SEE_MORE")) {
                num = C0RG.A0C;
            } else if (string2.equals("MEMBER_LIST_SEARCH")) {
                num = C0RG.A0N;
            } else if (string2.equals("THREAD_PARTICIPANT_SEARCH")) {
                num = C0RG.A0Y;
            } else if (string2.equals("FACEBOOK_FRIENDS_INVITE_FLOW")) {
                num = C0RG.A0j;
            } else {
                if (!string2.equals("GROUP_THREADS_FLOW_SEE_MORE")) {
                    throw AnonymousClass001.A0L(string2);
                }
                num = C0RG.A0u;
            }
            c34558GbV2.A0V = num;
            c34558GbV2.A0d = bundle.getString("search_text");
            c34558GbV2.A00 = bundle.getInt("preset_source");
            c34558GbV2.A0U = AbstractC22354AkF.A1b()[bundle.getInt("group_thread_results_surface")];
            if (bundle.containsKey("suggested_group_thread_result_id")) {
                c34558GbV2.A0X = AbstractC22356AkH.A0j(bundle, "suggested_group_thread_result_id");
            }
            c34558GbV2.A01 = bundle.getInt("is_community_channel");
            String string3 = bundle.getString("member_selection_mode", "NONE");
            C24750yX.A0C(string3);
            if (string3.equals("NONE")) {
                num2 = num3;
            } else if (string3.equals("SELECTED")) {
                num2 = C0RG.A01;
            } else {
                if (!string3.equals("UNSELECTED")) {
                    throw AnonymousClass001.A0L(string3);
                }
                num2 = C0RG.A0C;
            }
            c34558GbV2.A0W = num2;
            Serializable serializable = bundle.getSerializable("entry_point");
            if (serializable == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            CLR clr = (CLR) serializable;
            C24750yX.A0G(clr, 0);
            c34558GbV2.A0I = clr;
            List<User> parcelableArrayList2 = bundle.getParcelableArrayList("selected_user_map_values");
            if (parcelableArrayList2 == null) {
                parcelableArrayList2 = C17700kr.A00;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC93764aE.A03(parcelableArrayList2));
            for (User user : parcelableArrayList2) {
                linkedHashMap.put(user.A17, user);
            }
            c34558GbV2.A0m = C05A.A04(linkedHashMap);
            String str2 = c34558GbV2.A0d;
            if (str2 != null && str2.length() != 0) {
                c34558GbV2.A0u = true;
            }
            String string4 = bundle.getString("session_id");
            if (string4 == null) {
                string4 = C18P.A0i();
            }
            c34558GbV2.A0h = string4;
            c34558GbV2.A0g = bundle.getString("search_session_id");
            String string5 = bundle.getString("logging_title");
            if (string5 == null) {
                string5 = "";
            }
            c34558GbV2.A0f = string5;
            String string6 = bundle.getString("page_title");
            c34558GbV2.A0c = string6 != null ? string6 : "";
            int i3 = c34558GbV2.A01;
            Integer num4 = C0RG.A0C;
            c34558GbV2.A0e = i3 == AbstractC33026Fie.A00(num4) ? bundle.getString("invite_link") : null;
            c34558GbV2.A0J = AbstractC22720AqQ.A00(AbstractC22356AkH.A0h(bundle, "fb_group_type"));
            Serializable serializable2 = bundle.getSerializable("creation_flow_entrypoint");
            if (!(serializable2 instanceof Pj8) || (pj8 = (Pj8) serializable2) == null) {
                pj8 = Pj8.A0u;
            }
            c34558GbV2.A06 = pj8;
            GLJ gljA00 = this.A0Y.A00(getContext(), C2B8.A07);
            this.A08 = gljA00;
            C34558GbV c34558GbV3 = this.A05;
            if (c34558GbV3 != null) {
                Integer num5 = c34558GbV3.A0V;
                Integer num6 = C0RG.A01;
                if (num5 != num6 && num5 != C0RG.A0j && num5 != num4 && num5 != C0RG.A0u) {
                    c34558GbV = this.A05;
                    if (c34558GbV != null) {
                    }
                } else if (gljA00 == null) {
                    str = "impressionItemAccumulator";
                } else {
                    gljA00.A03(false);
                    A0A(this);
                    c34558GbV = this.A05;
                    if (c34558GbV != null) {
                        Integer num7 = c34558GbV.A0V;
                        if (num7 == num3) {
                            C0M4 c0m4 = this.A0H.A00;
                            C27743D2e.A00((C27743D2e) c0m4.get()).markerStart(833031685);
                            quickPerformanceLoggerA00 = C27743D2e.A00((C27743D2e) c0m4.get());
                            i = 833037423;
                        } else {
                            if (num7 == num4) {
                                quickPerformanceLoggerA00 = C27743D2e.A00((C27743D2e) C273418w.A0D(this.A0H));
                                i = 833036237;
                            }
                            string = bundle.getString("page_title");
                            if (string == null) {
                                this.A0D = string;
                                this.A04 = (ChannelCreationViewState) bundle.getParcelable("channel_creation_view_state");
                                this.A0C = bundle.getString("composer_prefill_text");
                                parcelableArrayList = bundle.getParcelableArrayList("selected_group_threads");
                                if (parcelableArrayList != null) {
                                }
                                this.A0E = bundle.getString("community_image_url");
                                return;
                            }
                            Resources resourcesA05 = AbstractC93744aC.A05(this);
                            C34558GbV c34558GbV4 = this.A05;
                            if (c34558GbV4 != null) {
                                if (c34558GbV4.A01 == AbstractC33026Fie.A00(num6)) {
                                    C34558GbV c34558GbV5 = this.A05;
                                    if (c34558GbV5 != null) {
                                        CLR clrA05 = c34558GbV5.A05();
                                        i2 = 2132020403;
                                        if (clrA05 == CLR.A06) {
                                            i2 = 2132020350;
                                        }
                                    }
                                } else {
                                    i2 = 2132019884;
                                }
                                string = AbstractC93744aC.A0k(resourcesA05, i2);
                                this.A0D = string;
                                this.A04 = (ChannelCreationViewState) bundle.getParcelable("channel_creation_view_state");
                                this.A0C = bundle.getString("composer_prefill_text");
                                parcelableArrayList = bundle.getParcelableArrayList("selected_group_threads");
                                if (parcelableArrayList != null) {
                                    Iterator itA0z = C18N.A0z(parcelableArrayList);
                                    while (itA0z.hasNext()) {
                                        ThreadSummary threadSummaryA0M = C18N.A0M(itA0z);
                                        C34558GbV c34558GbV6 = this.A05;
                                        if (c34558GbV6 != null) {
                                            C24750yX.A0F(threadSummaryA0M);
                                            c34558GbV6.A0C(threadSummaryA0M);
                                        }
                                    }
                                }
                                this.A0E = bundle.getString("community_image_url");
                                return;
                            }
                        }
                        quickPerformanceLoggerA00.markerStart(i);
                        string = bundle.getString("page_title");
                        if (string == null) {
                        }
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        return "community_invite_sheet";
    }

    @Override // p000X.C4AH
    public boolean Bqr() {
        if (A0L(new C35035GjS(this, 3), this) || A0O(this)) {
            return true;
        }
        return A0M(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x005e  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        MigColorScheme migColorScheme;
        String str;
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, 535435098);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        if (bundle != null) {
            C34558GbV c34558GbV = this.A05;
            str = "viewDataModel";
            if (c34558GbV != null) {
                c34558GbV.A0j.put("COPY_LINK", Boolean.valueOf(bundle.getBoolean("copy_link_enabled")));
                C34558GbV c34558GbV2 = this.A05;
                if (c34558GbV2 != null) {
                    c34558GbV2.A0j.put("SUGGESTED_GROUP", Boolean.valueOf(bundle.getBoolean("suggested_section_enabled")));
                    C34558GbV c34558GbV3 = this.A05;
                    if (c34558GbV3 != null) {
                        c34558GbV3.A0u = bundle.getBoolean("is_searching");
                        this.A0A = AbstractC22362AkN.A0k(this);
                        LithoView lithoViewA0E = ECH.A0E(this);
                        this.A03 = lithoViewA0E;
                        migColorScheme = this.A0A;
                        if (migColorScheme != null) {
                            str = "colorScheme";
                        } else {
                            ECF.A1L(lithoViewA0E, migColorScheme);
                            F2r f2r = new F2r(null, AbstractC93744aC.A0k(AbstractC93744aC.A05(this), 2132019874));
                            LithoView lithoView = this.A03;
                            str = "contentView";
                            if (lithoView != null) {
                                lithoView.A11(A01(AbstractC93734aB.A0y(new C31751Eru(AbstractC93734aB.A0y(f2r), 1))));
                                FrameLayout frameLayoutA0K = AbstractC22358AkJ.A0K(this);
                                frameLayoutA0K.setId(A0e);
                                frameLayoutA0K.setClickable(true);
                                frameLayoutA0K.setImportantForAccessibility(2);
                                LithoView lithoView2 = this.A03;
                                if (lithoView2 != null) {
                                    frameLayoutA0K.addView(lithoView2);
                                    C0DX.A08(2056105683, iA05);
                                    return frameLayoutA0K;
                                }
                            }
                        }
                    }
                }
            }
        } else {
            this.A0A = AbstractC22362AkN.A0k(this);
            LithoView lithoViewA0E2 = ECH.A0E(this);
            this.A03 = lithoViewA0E2;
            migColorScheme = this.A0A;
            if (migColorScheme != null) {
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-482163950);
        super.onDestroy();
        C27807D5h c27807D5h = (C27807D5h) C273418w.A0D(this.A0G);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        c27807D5h.A03(fbUserSession);
        C0DX.A08(-779367795, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        String str;
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        C34558GbV c34558GbV = this.A05;
        String str2 = "viewDataModel";
        if (c34558GbV != null) {
            bundle.putString("session_id", c34558GbV.A07());
            bundle.putString("search_session_id", c34558GbV.A0g);
            ECF.A1K(bundle, c34558GbV.A0O);
            bundle.putSerializable("entry_point", c34558GbV.A05());
            bundle.putString("fragment_layout_mode", AbstractC33025Fid.A00(c34558GbV.A0V));
            bundle.putInt("preset_source", c34558GbV.A00);
            bundle.putString("logging_title", c34558GbV.A0f);
            bundle.putParcelableArrayList("selected_user_map_values", AnonymousClass001.A0v(ECG.A17(c34558GbV.A0m)));
            switch (c34558GbV.A0W.intValue()) {
                case 1:
                    str = "SELECTED";
                    break;
                case 2:
                    str = "UNSELECTED";
                    break;
                default:
                    str = "NONE";
                    break;
            }
            bundle.putString("member_selection_mode", str);
            bundle.putBoolean("is_searching", c34558GbV.A0u);
            bundle.putInt("is_community_channel", c34558GbV.A01);
            Pj8 pj8 = c34558GbV.A06;
            if (pj8 != null) {
                bundle.putSerializable("creation_flow_entrypoint", pj8);
                String str3 = this.A0D;
                if (str3 == null) {
                    str2 = "title";
                } else {
                    bundle.putString("page_title", str3);
                    if (this.A05 != null) {
                        bundle.putBoolean("copy_link_enabled", !C24750yX.areEqual(r0.A0j.get("COPY_LINK"), false));
                        if (this.A05 != null) {
                            bundle.putBoolean("suggested_section_enabled", !C24750yX.areEqual(r0.A0j.get("SUGGESTED_GROUP"), false));
                            bundle.putParcelable("channel_creation_view_state", this.A04);
                            String strA05 = A05(this);
                            if (strA05 == null || strA05.length() == 0) {
                                return;
                            }
                            bundle.putString("search_text", strA05);
                            return;
                        }
                    }
                }
            } else {
                str2 = "creationFlowEntrypoint";
            }
        }
        C24750yX.A0O(str2);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        String str;
        int iA02 = C0DX.A02(1325797832);
        super.onStart();
        C34558GbV c34558GbV = this.A05;
        if (c34558GbV != null) {
            if (c34558GbV.A0V == C0RG.A00) {
                GLJ glj = this.A08;
                if (glj == null) {
                    str = "impressionItemAccumulator";
                } else {
                    glj.A03(true);
                }
            }
            C0DX.A08(-1503305645, iA02);
            return;
        }
        str = "viewDataModel";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A01 = AbstractC44921yC.A00(view);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            str = "fbUserSession";
        } else {
            C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 100309);
            C34558GbV c34558GbV = this.A05;
            str = "viewDataModel";
            if (c34558GbV != null) {
                ThreadKey threadKey = c34558GbV.A0O;
                if (threadKey != null) {
                    ECG.A1C(getViewLifecycleOwner(), ((C30392ELa) c29931LmA0L.get()).A01(threadKey), new C29961E3c(this, 38), 10);
                }
                C34558GbV c34558GbV2 = this.A05;
                if (c34558GbV2 != null) {
                    ThreadKey threadKey2 = c34558GbV2.A0O;
                    if (threadKey2 != null) {
                        LiveData liveDataAU7 = ((E9N) C272118f.A01(65894)).AU7(threadKey2);
                        if (liveDataAU7 != null) {
                            ECG.A1C(getViewLifecycleOwner(), liveDataAU7, new C29961E3c(this, 39), 10);
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}

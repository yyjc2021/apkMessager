package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.threadsettings2.profilepic.ProfilePictureViewerFragment;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.GkB, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35077GkB implements InterfaceC21949Ad8 {

    /* renamed from: $t */
    public final int f1854$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;

    public C35077GkB(Context context, View view, C0X0 c0x0, FbUserSession fbUserSession, FbUserSession fbUserSession2, ThreadKey threadKey, HRZ hrz, int i) {
        this.f1854$t = i;
        this.A00 = context;
        this.A02 = fbUserSession;
        this.A05 = threadKey;
        this.A04 = c0x0;
        this.A01 = hrz;
        this.A03 = fbUserSession2;
        this.A06 = view;
    }

    @Override // p000X.InterfaceC21949Ad8
    public final void CQH(C177968Xu c177968Xu) {
        boolean z;
        switch (this.f1854$t) {
            case 0:
                if (c177968Xu != null) {
                    C5TE c5te = (C5TE) AbstractC272018e.A05(67367);
                    Context context = (Context) this.A00;
                    FbUserSession fbUserSession = (FbUserSession) this.A02;
                    ThreadKey threadKey = (ThreadKey) this.A05;
                    ThreadSummary threadSummary = c177968Xu.A01;
                    Capabilities capabilitiesA01 = c5te.A01(context, fbUserSession, threadKey, threadSummary, (User) c177968Xu.A00.A00().get(AbstractC93744aC.A0P(threadKey.A02)), null);
                    C0X0 c0x0 = (C0X0) this.A04;
                    HRZ hrz = (HRZ) this.A01;
                    C18O.A1P(hrz, 4, capabilitiesA01);
                    C271918d c271918dA00 = C271918d.A00(100087);
                    FbUserSession fbUserSession2 = (FbUserSession) this.A03;
                    if (((GB4) c271918dA00.get()).A00(threadSummary)) {
                        View view = (View) this.A06;
                        ((C35520Gtj) hrz).A00.A01(fbUserSession2, FND.A2B, "group_title");
                        EnumC28011By enumC28011By = threadSummary.A0c;
                        if (enumC28011By == null || enumC28011By != EnumC28011By.A0E || !capabilitiesA01.A00(61)) {
                            if (C2TH.A04(threadSummary)) {
                                int i = C23337B4h.A0i;
                                AbstractC22407Al7.A03(context, AbstractC44921yC.A00(view), threadSummary.A0i, null, "thread_view", "thread_settings");
                                break;
                            } else if ((threadKey.A1L() || threadKey.A1P() || threadKey.A1A()) && !C2P5.A0F(threadSummary)) {
                                AbstractC272018e.A05(66090);
                                if (capabilitiesA01.A00(61)) {
                                    ((JX5) C273318u.A05(context, 114970)).A01(c0x0, fbUserSession2, threadSummary, capabilitiesA01).show();
                                    break;
                                }
                            }
                        } else {
                            ThreadKey threadKey2 = threadSummary.A0g;
                            if (((C52712Wn) AbstractC29061Hl.A06(fbUserSession2, 67855)).A00(14, threadKey2 != null ? threadKey2.A0w() : 0L)) {
                                C23335B4f.A0L.A00(AbstractC44921yC.A00(view), threadKey, null);
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                if (c177968Xu != null) {
                    C5TE c5te2 = (C5TE) AbstractC272018e.A05(67367);
                    Context context2 = (Context) this.A00;
                    FbUserSession fbUserSession3 = (FbUserSession) this.A02;
                    ThreadKey threadKey3 = (ThreadKey) this.A05;
                    ThreadSummary threadSummary2 = c177968Xu.A01;
                    Capabilities capabilitiesA012 = c5te2.A01(context2, fbUserSession3, threadKey3, threadSummary2, (User) c177968Xu.A00.A00().get(AbstractC93744aC.A0P(threadKey3.A02)), null);
                    C0X0 c0x02 = (C0X0) this.A04;
                    HRZ hrz2 = (HRZ) this.A01;
                    C18O.A1P(hrz2, 4, capabilitiesA012);
                    C271918d c271918dA002 = C271918d.A00(100087);
                    C271918d c271918dA003 = C271918d.A00(82028);
                    FbUserSession fbUserSession4 = (FbUserSession) this.A03;
                    if (((GB4) c271918dA002.get()).A00(threadSummary2)) {
                        View view2 = (View) this.A06;
                        ((C35520Gtj) hrz2).A00.A01(fbUserSession4, FND.A2g, "group_image");
                        if (capabilitiesA012.A00(60) && ((GB4) c271918dA002.get()).A00(threadSummary2)) {
                            if (C2TH.A04(threadSummary2)) {
                                int i2 = C23337B4h.A0i;
                                AbstractC22407Al7.A03(context2, AbstractC44921yC.A00(view2), threadSummary2.A0i, null, "thread_view", "thread_settings");
                                break;
                            } else {
                                EnumC28011By enumC28011By2 = threadSummary2.A0c;
                                if (enumC28011By2 != null && enumC28011By2 != EnumC28011By.A0E) {
                                    c271918dA003.get();
                                    GEi.A01(c0x02, CallerContext.A0C("DefaultContextRowActionUiImpl", "messenger_thread_settings_set_group_name"), threadSummary2);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 2:
                if (c177968Xu != null) {
                    C5TE c5te3 = (C5TE) AbstractC272018e.A05(67367);
                    Context context3 = (Context) this.A00;
                    FbUserSession fbUserSession5 = (FbUserSession) this.A02;
                    ThreadKey threadKey4 = (ThreadKey) this.A05;
                    ThreadSummary threadSummary3 = c177968Xu.A01;
                    Map mapA00 = c177968Xu.A00.A00();
                    long j = threadKey4.A02;
                    C18O.A1P(this.A01, 4, c5te3.A01(context3, fbUserSession5, threadKey4, threadSummary3, (User) mapA00.get(AbstractC93744aC.A0P(j)), null));
                    C271918d c271918dA004 = C271918d.A00(100087);
                    FbUserSession fbUserSession6 = (FbUserSession) this.A03;
                    GB4 gb4 = (GB4) c271918dA004.get();
                    ImmutableList immutableList = threadSummary3.A1B;
                    C24750yX.A0C(immutableList);
                    ArrayList arrayListA1R = AnonymousClass177.A1R(immutableList);
                    Iterator<E> it = immutableList.iterator();
                    while (it.hasNext()) {
                        arrayListA1R.add(AbstractC93734aB.A0j(it).A05);
                    }
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    for (Object obj : arrayListA1R) {
                        AbstractC22358AkJ.A1V(((ParticipantInfo) obj).A0G.f3830id, ((FbUserSessionImpl) fbUserSession6).A00, obj, arrayListA0t);
                    }
                    if ((arrayListA0t instanceof Collection) && arrayListA0t.isEmpty()) {
                        z = false;
                    } else {
                        Iterator it2 = arrayListA0t.iterator();
                        while (it2.hasNext()) {
                            if (((ParticipantInfo) it2.next()).A0O) {
                                z = true;
                            }
                        }
                        z = false;
                    }
                    if (threadSummary3.A0i.A1F()) {
                        if (AbstractC93754aD.A1Y(gb4.A05) || z) {
                            Cf2.A00(context3, String.valueOf(j));
                            break;
                        }
                    }
                }
                break;
            default:
                if (c177968Xu != null) {
                    C5TE c5te4 = (C5TE) AbstractC272018e.A05(67367);
                    Context context4 = (Context) this.A00;
                    FbUserSession fbUserSession7 = (FbUserSession) this.A02;
                    ThreadKey threadKey5 = (ThreadKey) this.A05;
                    ThreadSummary threadSummary4 = c177968Xu.A01;
                    Capabilities capabilitiesA013 = c5te4.A01(context4, fbUserSession7, threadKey5, threadSummary4, (User) c177968Xu.A00.A00().get(AbstractC93744aC.A0P(threadKey5.A02)), null);
                    C0X0 c0x03 = (C0X0) this.A04;
                    C18O.A1P(this.A01, 4, capabilitiesA013);
                    Parcelable parcelable = (Parcelable) this.A03;
                    ThreadKey threadKey6 = threadSummary4.A0i;
                    if (threadKey6.A1F()) {
                        UserKey userKeyA0P = AbstractC93744aC.A0P(threadKey6.A02);
                        ProfilePictureViewerFragment profilePictureViewerFragment = new ProfilePictureViewerFragment();
                        Bundle bundleA0G = C18N.A0G();
                        bundleA0G.putParcelable("user_key", userKeyA0P);
                        bundleA0G.putString("display_name", threadSummary4.A1s);
                        bundleA0G.putParcelable(C18M.A00(415), parcelable);
                        profilePictureViewerFragment.setArguments(bundleA0G);
                        profilePictureViewerFragment.A0x(c0x03, "ProfilePictureViewerFragment");
                        break;
                    }
                }
                break;
        }
    }
}

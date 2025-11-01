package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.communitycreation.communitycreationmodel.CommunityCreationState;
import com.facebook.messaging.communitymessaging.communitycreation.communitycreationmodel.CommunityTemplate;
import com.facebook.messaging.data.repository.threadsummary.interfaces.ThreadSummaryDataModel;
import com.facebook.messaging.data.repository.user.UserDataModel;
import com.facebook.messaging.groups.plugins.core.threadsettings.memberssurface.GroupMembersSurface;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.profile.ProfilePopoverFragment;
import com.facebook.messaging.profile.launcher.ProfileFragmentParams;
import com.facebook.messaging.wellbeing.selfremediation.plugins.block.threadsettingsclickhandler.blockuser.ThreadSettingsBlockUserClickHandler;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.facebook.xapp.messaging.profile.logging.ContextualProfileLoggingData;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashSet;
import java.util.List;

/* renamed from: X.Gba */
/* loaded from: classes7.dex */
public final class C34563Gba implements Observer {

    /* renamed from: $t */
    public final int f1818$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    @NeverInline
    public C34563Gba(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f1818$t = i;
        this.A00 = obj2;
        this.A01 = obj;
        this.A03 = obj4;
        this.A02 = obj3;
    }

    @Override // androidx.lifecycle.Observer
    public /* bridge */ /* synthetic */ void onChanged(Object obj) throws NumberFormatException {
        UserKey userKeyA0P;
        User userA00;
        String strA0l;
        Integer num;
        switch (this.f1818$t) {
            case 0:
                ThreadSummary threadSummaryA0j = AbstractC22358AkJ.A0j(obj);
                if (threadSummaryA0j != null) {
                    ((C32958Fg0) AbstractC165617oR.A0o(this.A02)).A01((C0X0) this.A01, (FbUserSession) this.A00, (ThreadKey) this.A03, threadSummaryA0j, EnumC113315Th.A0M);
                    return;
                }
                return;
            case 1:
                ThreadSummaryDataModel threadSummaryDataModel = (ThreadSummaryDataModel) obj;
                C24750yX.A0G(threadSummaryDataModel, 0);
                ThreadSummary threadSummary = threadSummaryDataModel.A00;
                if (threadSummary != null) {
                    if (C18N.A1X(ECG.A0d(82554), 36324179100652918L)) {
                        strA0l = threadSummary.A1s;
                        if (strA0l == null) {
                            strA0l = "";
                        }
                    } else {
                        strA0l = AbstractC93744aC.A0l(AbstractC93744aC.A05((Fragment) this.A03), threadSummary.A1s, 2132023290);
                        C24750yX.A0F(strA0l);
                    }
                    if (strA0l.length() >= 75) {
                        strA0l = C24750yX.A05(strA0l, 0, 75);
                    }
                    C23339B4j c23339B4j = (C23339B4j) this.A03;
                    DAT dat = c23339B4j.A03;
                    if (dat != null) {
                        Long l = (Long) this.A02;
                        CommunityTemplate communityTemplate = (CommunityTemplate) c23339B4j.A0B.getValue();
                        if (communityTemplate == null || (num = communityTemplate.A02) == null) {
                            num = C0RG.A0j;
                        }
                        String strA01 = AbstractC27818D5t.A01(num);
                        String[] stringArray = c23339B4j.requireArguments().getStringArray(AbstractC22351AkC.A00(496));
                        List listA0D = stringArray != null ? AbstractC061004r.A0D(stringArray) : C17700kr.A00;
                        CommunityCreationState communityCreationState = (CommunityCreationState) dat.A00.getValue();
                        if (communityCreationState != null) {
                            DAT.A02(CommunityCreationState.A00(null, communityCreationState, null, null, null, null, null, null, l, null, null, null, null, null, null, null, null, 118783, true), dat);
                            dat.A08(strA01, listA0D);
                        }
                        DAT dat2 = c23339B4j.A03;
                        if (dat2 != null) {
                            dat2.A06(strA0l);
                            DAT dat3 = c23339B4j.A03;
                            if (dat3 != null) {
                                dat3.A05(AbstractC93744aC.A0k(AbstractC93744aC.A05(c23339B4j), 2132023291));
                                Uri uri = threadSummary.A0S;
                                if (uri != null) {
                                    DAT dat4 = c23339B4j.A03;
                                    if (dat4 != null) {
                                        dat4.A07(uri.toString());
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    C24750yX.A0O("communityCreationViewData");
                    throw C0RU.createAndThrow();
                }
                return;
            case 2:
                ThreadSummaryDataModel threadSummaryDataModel2 = (ThreadSummaryDataModel) obj;
                C23112AxO c23112AxO = (C23112AxO) this.A03;
                c23112AxO.A00 = threadSummaryDataModel2;
                String str = threadSummaryDataModel2.A02;
                C24750yX.A0C(str);
                if (str.equals("SUCCESS") || str.equals("DATA_NOT_EXIST")) {
                    ThreadSummary threadSummary2 = c23112AxO.A00.A00;
                    if (c23112AxO.A01 == null) {
                        if (threadSummary2 != null) {
                            userKeyA0P = C5T5.A00(threadSummary2, (UserKey) this.A02);
                        } else {
                            ThreadKey threadKey = (ThreadKey) this.A01;
                            if (ThreadKey.A0q(threadKey)) {
                                userKeyA0P = AbstractC93744aC.A0P(threadKey.A02);
                            }
                            userKeyA0P = null;
                            c23112AxO.A01 = userKeyA0P;
                        }
                        if (userKeyA0P != null) {
                            c23112AxO.addSource(((C30299EHe) C273418w.A0D(c23112AxO.A08)).A00(userKeyA0P), c23112AxO.A05);
                        } else {
                            userKeyA0P = null;
                        }
                        c23112AxO.A01 = userKeyA0P;
                    }
                    if (threadSummary2 != null) {
                        ((C30299EHe) C273418w.A0D(c23112AxO.A08)).A02(new C35065Gjw(c23112AxO, 0), threadSummary2);
                    }
                }
                C23112AxO.A00(c23112AxO);
                return;
            case 3:
                ThreadSummaryDataModel threadSummaryDataModel3 = (ThreadSummaryDataModel) obj;
                C24750yX.A0G(threadSummaryDataModel3, 0);
                ThreadSummary threadSummary3 = threadSummaryDataModel3.A00;
                if (threadSummary3 != null) {
                    GroupMembersSurface groupMembersSurface = (GroupMembersSurface) this.A03;
                    ((C34424GQq) C273418w.A0D(groupMembersSurface.A02)).A06(((Fragment) this.A00).getParentFragmentManager(), groupMembersSurface.A01, threadSummary3, FNA.A0c, null, (User) this.A02, false);
                    break;
                }
                break;
            case 4:
                UserDataModel userDataModel = (UserDataModel) obj;
                C24750yX.A0G(userDataModel, 0);
                if (!"SUCCESS".equals(userDataModel.A02) || (userA00 = userDataModel.A00) == null) {
                    userA00 = ((ProfileFragmentParams) this.A01).A00();
                }
                ProfileFragmentParams profileFragmentParams = (ProfileFragmentParams) this.A01;
                C2N6.A06(profileFragmentParams);
                MigColorScheme migColorScheme = profileFragmentParams.A01;
                ParcelableSecondaryData parcelableSecondaryData = profileFragmentParams.A03;
                EnumC28011By enumC28011By = profileFragmentParams.A00;
                ContextualProfileLoggingData contextualProfileLoggingData = profileFragmentParams.A04;
                String str2 = profileFragmentParams.A05;
                HashSet hashSetA0y = C18N.A0y(profileFragmentParams.A06);
                C24750yX.A0F(userA00);
                ProfileFragmentParams profileFragmentParams2 = new ProfileFragmentParams(enumC28011By, migColorScheme, userA00, parcelableSecondaryData, contextualProfileLoggingData, str2, ECJ.A0m(userA00, "user", hashSetA0y, hashSetA0y));
                EVt eVt = new EVt();
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putParcelable("profile_fragment_params", profileFragmentParams2);
                ThreadKey threadKeyA0T = ECG.A0T(profileFragmentParams.A05);
                eVt.setArguments(bundleA0G);
                ProfilePopoverFragment profilePopoverFragment = (ProfilePopoverFragment) this.A02;
                profilePopoverFragment.A00 = eVt;
                if (threadKeyA0T == null) {
                    profilePopoverFragment.A1T();
                    return;
                } else {
                    ((GAa) this.A03).A00(profilePopoverFragment, new C34559GbW(bundleA0G, profilePopoverFragment, 10), (FbUserSession) this.A00, threadKeyA0T);
                    return;
                }
            default:
                UserDataModel userDataModel2 = (UserDataModel) obj;
                C24750yX.A0G(userDataModel2, 0);
                User user = userDataModel2.A00;
                if (user != null) {
                    LiveData liveData = (LiveData) this.A02;
                    ThreadSettingsBlockUserClickHandler threadSettingsBlockUserClickHandler = (ThreadSettingsBlockUserClickHandler) this.A03;
                    FbUserSession fbUserSession = (FbUserSession) this.A00;
                    ThreadSummary threadSummary4 = (ThreadSummary) this.A01;
                    liveData.removeObserver(this);
                    if (!((C34151G9m) AbstractC272018e.A05(100042)).A00(threadSettingsBlockUserClickHandler.A03, user)) {
                        threadSettingsBlockUserClickHandler.A04.Cfy(3);
                        return;
                    } else {
                        Context context = threadSettingsBlockUserClickHandler.A00;
                        ((C34424GQq) C273318u.A05(context, 99573)).A06(threadSettingsBlockUserClickHandler.A01, fbUserSession, threadSummary4, FNA.A0c, (MigColorScheme) C273318u.A05(context, 66203), user, false);
                        return;
                    }
                }
                return;
        }
        ((LiveData) this.A01).removeObserver(this);
    }
}

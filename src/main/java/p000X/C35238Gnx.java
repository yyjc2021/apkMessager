package p000X;

import android.content.Context;
import android.view.MenuItem;
import android.view.inputmethod.InputMethodManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.wellbeing.selfremediation.globalblock.redesign.BlockPeoplePickerActivityV2;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableSet;
import java.util.Set;

/* renamed from: X.Gnx */
/* loaded from: classes7.dex */
public final class C35238Gnx implements InterfaceC44298KuJ {

    /* renamed from: $t */
    public final int f1887$t;
    public final Object A00;

    public C35238Gnx(Object obj, int i) {
        this.f1887$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:150:0x00e7  */
    @Override // p000X.InterfaceC44298KuJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CRB(InterfaceC36419HRz interfaceC36419HRz) {
        C30606EVx c30606EVx;
        GLL gll;
        boolean z;
        Set set;
        Set set2;
        C30606EVx c30606EVx2;
        MenuItem menuItem;
        String str;
        User user;
        switch (this.f1887$t) {
            case 0:
                EVq.A08((EVq) this.A00, ((EYC) interfaceC36419HRz).A06, !r12.A01);
                return;
            case 1:
                C24750yX.A0G(interfaceC36419HRz, 0);
                if (!(interfaceC36419HRz instanceof EYC) || (gll = (c30606EVx = (C30606EVx) this.A00).A05) == null) {
                    return;
                }
                EYC eyc = (EYC) interfaceC36419HRz;
                C24750yX.A0G(eyc, 0);
                User user2 = eyc.A06;
                if (user2 != null) {
                    UserKey userKey = user2.A0n;
                    if (eyc.A01) {
                        gll.A0A.A1X(userKey, false);
                        if (gll.A07 == FKO.A02) {
                            set = gll.A0F;
                            if (!set.contains(userKey)) {
                                set2 = gll.A0G;
                                set2.add(userKey);
                            }
                            set.remove(userKey);
                        } else {
                            set = gll.A0D;
                            if (!set.contains(userKey)) {
                                set2 = gll.A0E;
                                set2.add(userKey);
                            }
                            set.remove(userKey);
                        }
                    } else {
                        gll.A0A.A1X(userKey, true);
                        if (gll.A07 == FKO.A02) {
                            set = gll.A0G;
                            if (!set.contains(userKey)) {
                                set2 = gll.A0F;
                                set2.add(userKey);
                            }
                            set.remove(userKey);
                        } else {
                            set = gll.A0E;
                            if (!set.contains(userKey)) {
                                set2 = gll.A0D;
                                set2.add(userKey);
                            }
                            set.remove(userKey);
                        }
                    }
                    if (GLL.A00(gll) == 0 && (c30606EVx2 = gll.A09.A00.A00) != null && (menuItem = c30606EVx2.A01) != null) {
                        menuItem.setEnabled(false);
                    }
                }
                MenuItem menuItem2 = c30606EVx.A01;
                if (menuItem2 != null) {
                    if (gll.A04()) {
                        z = GLL.A00(gll) > 0;
                    }
                    menuItem2.setEnabled(z);
                    return;
                }
                return;
            case 2:
                C24750yX.A0G(interfaceC36419HRz, 0);
                HMA hma = ((C32801FcE) this.A00).A05;
                BlockPeoplePickerActivityV2 blockPeoplePickerActivityV2 = (BlockPeoplePickerActivityV2) hma;
                LithoView lithoView = blockPeoplePickerActivityV2.A01;
                if (lithoView != null) {
                    InputMethodManager inputMethodManager = blockPeoplePickerActivityV2.A00;
                    if (inputMethodManager == null) {
                        str = "inputMethodManager";
                        break;
                    } else {
                        inputMethodManager.hideSoftInputFromWindow(lithoView.getWindowToken(), 0);
                    }
                }
                User user3 = ((EYC) interfaceC36419HRz).A06;
                C24750yX.A0C(user3);
                FNA fna = FNA.A02;
                EnumC32502FMu enumC32502FMu = EnumC32502FMu.A02;
                BlockPeoplePickerActivityV2 blockPeoplePickerActivityV22 = (BlockPeoplePickerActivityV2) hma;
                C34424GQq c34424GQq = (C34424GQq) AbstractC272018e.A07(blockPeoplePickerActivityV22, 99573);
                FbUserSession fbUserSessionA2g = blockPeoplePickerActivityV22.A2g();
                C30601EVp c30601EVp = blockPeoplePickerActivityV22.A02;
                if (c30601EVp == null) {
                    throw AnonymousClass001.A0O();
                }
                C0X0 c0x0A0C = AbstractC22355AkG.A0C(c30601EVp);
                C24750yX.A0G(fbUserSessionA2g, 0);
                C2BR c2br = (C2BR) AbstractC93744aC.A0f(c34424GQq.A01, 66826);
                Context context = c34424GQq.A00;
                UserKey userKey2 = user3.A0n;
                C24750yX.A0C(userKey2);
                c2br.A00(context, fbUserSessionA2g, userKey2).A02(new C35090GkQ(c0x0A0C, fbUserSessionA2g, fna, enumC32502FMu, null, c34424GQq, null, user3));
                return;
            default:
                C24750yX.A0G(interfaceC36419HRz, 0);
                C23353B4z c23353B4z = (C23353B4z) this.A00;
                int i = C23353B4z.A0H;
                Context context2 = c23353B4z.A00;
                if (context2 == null) {
                    str = "context";
                    break;
                } else {
                    C27801Bb c27801BbA0U = ECF.A0U(context2, 65901);
                    EYC eyc2 = (EYC) interfaceC36419HRz;
                    if (!(interfaceC36419HRz instanceof EYC) || eyc2 == null || (user = eyc2.A06) == null) {
                        return;
                    }
                    UserKey userKey3 = user.A0n;
                    boolean z2 = !eyc2.A01;
                    C30601EVp c30601EVp2 = c23353B4z.A04;
                    if (c30601EVp2 != null) {
                        c30601EVp2.A1X(C51S.A00((C51S) c27801BbA0U.get(), userKey3), z2);
                    }
                    C23141Axs c23141Axs = c23353B4z.A08;
                    if (c23141Axs == null) {
                        str = "viewModel";
                        break;
                    } else {
                        C30601EVp c30601EVp3 = c23353B4z.A04;
                        ImmutableSet immutableSetA08 = c30601EVp3 != null ? ImmutableSet.A08(c30601EVp3.A0N) : null;
                        NotesAudienceControlType notesAudienceControlType = c23353B4z.A09;
                        if (notesAudienceControlType != null) {
                            c23141Axs.A00(notesAudienceControlType, immutableSetA08);
                            return;
                        } else {
                            str = "selectedOptionTag";
                            break;
                        }
                    }
                }
                break;
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}

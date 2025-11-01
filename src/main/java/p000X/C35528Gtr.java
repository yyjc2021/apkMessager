package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.plugins.channelinvite.memberlistinviteaction.MemberListInviteActionImplementation;
import com.facebook.messaging.communitymessaging.plugins.communitieschatsdrawerfoldersection.bulkhidemenuitem.C0131x225285dd;
import com.facebook.messaging.communitymessaging.plugins.communitieschatsdrawerfoldersection.navbarmenuitem.CommunitiesChatsDrawerFolderSectionMenuItemImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.threadlist.multiselect.plugins.folder.bulkunreadmenuitem.BulkUnreadMenuItemImplementation;
import com.facebook.messaging.threadlist.multiselect.plugins.folder.multiselectmenuitem.MultiSelectMenuItemImplementation;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Gtr, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35528Gtr implements E8E {

    /* renamed from: $t */
    public final int f1913$t;
    public final Object A00;

    public C35528Gtr(Object obj, int i) {
        this.f1913$t = i;
        this.A00 = obj;
    }

    @Override // p000X.E8E
    public final boolean CAQ(View view) {
        Context context;
        EnumC680638i enumC680638i;
        switch (this.f1913$t) {
            case 0:
                C24750yX.A0G(view, 0);
                MemberListInviteActionImplementation memberListInviteActionImplementation = (MemberListInviteActionImplementation) this.A00;
                FbUserSession fbUserSession = memberListInviteActionImplementation.A02;
                String strA0i = C18P.A0i();
                C273418w.A0G(memberListInviteActionImplementation.A03);
                Context context2 = memberListInviteActionImplementation.A00;
                C0X0 c0x0 = memberListInviteActionImplementation.A01;
                ThreadKey threadKey = memberListInviteActionImplementation.A04;
                ThreadSummary threadSummary = memberListInviteActionImplementation.A05;
                DAA.A00(context2, c0x0, Pj8.A0u, fbUserSession, threadKey, threadSummary, strA0i, "thread_settings", AbstractC22351AkC.A00(463));
                C273418w.A0G(memberListInviteActionImplementation.A03);
                DAA.A03(fbUserSession, AbstractC44921yC.A00(view), CLR.A0E, threadKey, threadSummary != null ? AbstractC165617oR.A0r(threadSummary.A06) : null, strA0i);
                return true;
            case 1:
                context = ((C0131x225285dd) this.A00).A00;
                enumC680638i = EnumC680638i.HIDE;
                break;
            case 2:
                CommunitiesChatsDrawerFolderSectionMenuItemImplementation communitiesChatsDrawerFolderSectionMenuItemImplementation = (CommunitiesChatsDrawerFolderSectionMenuItemImplementation) this.A00;
                Cv7.A00(communitiesChatsDrawerFolderSectionMenuItemImplementation.A00, communitiesChatsDrawerFolderSectionMenuItemImplementation.A01, communitiesChatsDrawerFolderSectionMenuItemImplementation.A02, null).A01(AbstractC22351AkC.A00(137), null);
                return true;
            case 3:
                EWI.A0A((EWI) ((C28220DQs) this.A00).A00, false);
                return true;
            case 4:
                return true;
            case 5:
                context = ((BulkUnreadMenuItemImplementation) this.A00).A00;
                enumC680638i = EnumC680638i.UNREAD;
                break;
            default:
                C24750yX.A0G(view, 0);
                GQ3 gq3 = (GQ3) AbstractC272018e.A05(68400);
                MultiSelectMenuItemImplementation multiSelectMenuItemImplementation = (MultiSelectMenuItemImplementation) this.A00;
                EOX eoxA01 = gq3.A01(view, (MigColorScheme) C273318u.A05(multiSelectMenuItemImplementation.A00, 66203));
                EnumC28011By enumC28011By = multiSelectMenuItemImplementation.A02;
                C24750yX.A0G(enumC28011By, 1);
                B0O b0o = new B0O();
                AbstractC22352AkD.A1A(EnumC81693qi.A1F, b0o);
                C30440ENe.A02(b0o, enumC28011By);
                eoxA01.A04.add(2132028771).setOnMenuItemClickListener(new MenuItemOnMenuItemClickListenerC34474Ga2(multiSelectMenuItemImplementation, 3));
                eoxA01.A01();
                return true;
        }
        AbstractC35411fv.A01(context, enumC680638i);
        AbstractC35411fv.A02(context, false);
        return true;
    }
}

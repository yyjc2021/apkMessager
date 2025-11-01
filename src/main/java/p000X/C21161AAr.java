package p000X;

import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.contacts.graphql.Contact;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.messaging.profilepicture.protocol.GetLoggedInUserProfilePicGraphQlResult;
import com.facebook.user.model.User;
import com.facebook.user.profilepic.PicSquareUrlWithSize;
import com.google.common.collect.ImmutableList;

/* renamed from: X.AAr */
/* loaded from: classes5.dex */
public final class C21161AAr implements C4G0, CallerContextable {
    public static final CallerContext A06 = CallerContext.A09(C21161AAr.class, "messenger_profile_picture");
    public static final String __redex_internal_original_name = "MessagingProfilePictureServiceHandler";
    public final C34919GhY A05 = (C34919GhY) AbstractC272018e.A05(100902);
    public final C9D1 A04 = (C9D1) AbstractC272018e.A05(69262);
    public final C1UK A03 = (C1UK) C272118f.A01(65733);
    public final C44T A00 = (C44T) C272118f.A01(69405);
    public final C8NJ A02 = (C8NJ) C272118f.A01(66356);
    public final C472926b A01 = (C472926b) AbstractC272018e.A05(16740);

    @Override // p000X.C4G0
    public OperationResult BQf(C1NL c1nl) {
        String str = c1nl.A06;
        if (!str.equals(C18M.A00(576))) {
            throw AbstractC10760Rg.A04("Unrecognized operation type: ", str);
        }
        FbUserSession fbUserSession = c1nl.A01;
        C0CO.A02(fbUserSession);
        Parcelable parcelable = c1nl.A00.getParcelable("set_profile_pic_params");
        C1UK c1uk = this.A03;
        C34919GhY c34919GhY = this.A05;
        CallerContext callerContext = A06;
        c1uk.A06(callerContext, c34919GhY, parcelable);
        GetLoggedInUserProfilePicGraphQlResult getLoggedInUserProfilePicGraphQlResult = (GetLoggedInUserProfilePicGraphQlResult) c1uk.A06(callerContext, this.A04, null);
        C1CP c1cp = new C1CP();
        c1cp.A02((User) AbstractC272018e.A05(66265));
        c1cp.A0h = getLoggedInUserProfilePicGraphQlResult.A01;
        c1cp.A0O = getLoggedInUserProfilePicGraphQlResult.A00;
        User user = new User(c1cp);
        this.A00.Ctl(user);
        Contact contact = (Contact) this.A02.A00(fbUserSession, this.A01.A01("messaging profile picture sync", user.A17)).next();
        if (contact != null) {
            if (user.A04() != null) {
                ImmutableList<PicSquareUrlWithSize> immutableList = user.A04().mPicSquareUrlsWithSizes;
                if (immutableList.size() == 3 && immutableList.get(0) != null && immutableList.get(1) != null && immutableList.get(2) != null) {
                    C176728My c176728My = new C176728My(contact);
                    c176728My.A0o = immutableList.get(0).url;
                    c176728My.A0B = immutableList.get(0).size;
                    c176728My.A0Z = immutableList.get(1).url;
                    c176728My.A05 = immutableList.get(1).size;
                    c176728My.A0e = immutableList.get(2).url;
                    c176728My.A06 = immutableList.get(2).size;
                    contact = new Contact(c176728My);
                }
            }
            ((C176588Mk) C1C7.A04(fbUserSession, 66343)).A00(contact);
            ImmutableList immutableListM411of = ImmutableList.m411of((Object) user);
            ((C101024nf) C1C7.A04(fbUserSession, 49395)).A01(immutableListM411of);
            ((C48332Ba) C1C7.A04(fbUserSession, 65744)).A03(immutableListM411of);
        }
        return OperationResult.A00;
    }
}

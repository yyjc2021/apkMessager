package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.ContextChain;

/* renamed from: X.436, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class AnonymousClass436 {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String[] A00(CallerContext callerContext) {
        String string;
        String str;
        String str2;
        String[] strArr;
        String strA00;
        ContextChain contextChainA00;
        ContextChain contextChain = callerContext.A01;
        if (contextChain == null || (contextChainA00 = contextChain.A00()) == null || (string = contextChainA00.toString()) == null) {
            string = "";
        }
        switch (string.hashCode()) {
            case -617023873:
                str = "pi:FEED";
                if (string.equals(str)) {
                    return new String[]{"FeedFiltersFragment:native_newsfeed", "NewsFeedFragment:native_newsfeed"};
                }
                return new String[0];
            case -206365774:
                str = "pi:STORIES";
                if (string.equals(str)) {
                }
                return new String[0];
            case -158143503:
                str2 = "i:profile_data";
                if (string.equals(str2)) {
                    strArr = new String[1];
                    strA00 = "ProfileFragment:timeline";
                    strArr[0] = strA00;
                    return strArr;
                }
                return new String[0];
            case 13617171:
                if (string.equals("p:friends_home")) {
                    strArr = new String[1];
                    strA00 = C18M.A00(745);
                    strArr[0] = strA00;
                    return strArr;
                }
                return new String[0];
            case 650492200:
                str2 = "pi:profile";
                if (string.equals(str2)) {
                }
                return new String[0];
            default:
                return new String[0];
        }
    }
}

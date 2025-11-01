package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.modelutil.BaseModelWithTree;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.google.common.collect.ImmutableList;

/* loaded from: classes8.dex */
public abstract class HVB {
    public static final C56522SCd A00(FbUserSession fbUserSession, C6J9 c6j9) {
        if (!C18N.A1X(AbstractC93734aB.A0o(fbUserSession, 1), 72343321032468323L)) {
            return A01(c6j9);
        }
        C56522SCd c56522SCd = (C56522SCd) c6j9.A02("GraphQLMedia");
        if (c56522SCd != null) {
            return c56522SCd;
        }
        c6j9.A02("GraphQLStoryProps");
        return null;
    }

    public static final C56522SCd A01(C6J9 c6j9) {
        if (c6j9 == null) {
            return null;
        }
        c6j9.A02("GraphQLStoryProps");
        return (C56522SCd) c6j9.A02("GraphQLMedia");
    }

    public static final void A02(C6J9 c6j9) {
        VideoPlayerParams videoPlayerParams;
        if (c6j9 == null || (videoPlayerParams = c6j9.A03) == null || !videoPlayerParams.A1i) {
            return;
        }
        c6j9.A02("GraphQLStoryPropsAdBreak");
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0014  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A03(FbUserSession fbUserSession, C6J9 c6j9, boolean z) {
        boolean z2;
        boolean z3;
        Object objA02;
        Enum enumA0P;
        if (!C18N.A1X(C1CO.A0A(fbUserSession), 36312947765811372L)) {
            z2 = z;
        }
        C56522SCd c56522SCdA01 = A01(c6j9);
        if (c56522SCdA01 != null) {
            Enum enumA0P2 = c56522SCdA01.A0P(EnumC39998IyN.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 968642340);
            if (enumA0P2 == EnumC39998IyN.UNAVAILABLE || enumA0P2 == EnumC39998IyN.AVAILABLE_BUT_SILENT) {
                z3 = true;
            } else {
                z3 = false;
                if (enumA0P2 == EnumC39998IyN.AVAILABLE_BUT_MUTED) {
                }
            }
        } else {
            z3 = false;
        }
        if (z2) {
            if (c6j9 != null) {
                BaseModelWithTree baseModelWithTree = (BaseModelWithTree) c6j9.A02("GraphQLMedia");
                if (baseModelWithTree != null) {
                    z3 = z3 || (enumA0P = baseModelWithTree.A0P(EnumC39998IyN.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 968642340)) == EnumC39998IyN.UNAVAILABLE || enumA0P == EnumC39998IyN.AVAILABLE_BUT_SILENT || enumA0P == EnumC39998IyN.AVAILABLE_BUT_MUTED;
                }
            }
        } else {
            objA02 = c6j9 != null ? c6j9.A02("IsForceMute") : null;
        }
        if (C18O.A1Y(objA02, true)) {
            return true;
        }
        return z3;
    }

    public static final boolean A04(C6J9 c6j9) {
        VideoPlayerParams videoPlayerParams;
        VideoPlayerParams videoPlayerParams2;
        if (c6j9 != null && (videoPlayerParams2 = c6j9.A03) != null && videoPlayerParams2.A0X == C6J4.RTC_HUDDLE && !videoPlayerParams2.A1Z) {
            return true;
        }
        C56522SCd c56522SCdA01 = A01(c6j9);
        if (c56522SCdA01 == null || !c56522SCdA01.A0V(1659518909)) {
            return c6j9 != null && (videoPlayerParams = c6j9.A03) != null && videoPlayerParams.A1Z && videoPlayerParams.A0X == C6J4.RTC_HUDDLE && videoPlayerParams.A0Y == C6J2.VOD_READY;
        }
        return true;
    }

    public static final boolean A05(C6J9 c6j9) {
        ImmutableList immutableListA0O;
        A02(c6j9);
        C56522SCd c56522SCdA01 = A01(c6j9);
        if (c56522SCdA01 == null || (immutableListA0O = c56522SCdA01.A0O(EnumC39975Ixw.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -2074090195)) == null) {
            return false;
        }
        return immutableListA0O.contains(EnumC39975Ixw.CONTAINS_NEARLY_COMPLETE_LICENSED);
    }
}

package com.facebook.common.json;

import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.auth.viewercontext.ViewerContextDeserializer;
import com.facebook.dbllite.data.DblLiteCredentials;
import com.facebook.dbllite.data.DblLiteCredentialsDeserializer;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.facebook.quickpromotion.protocol.QuickPromotionDefinitionsFetchResult;
import com.facebook.quickpromotion.protocol.QuickPromotionDefinitionsFetchResultDeserializer;
import com.facebook.user.model.Name;
import com.facebook.user.model.NameDeserializer;
import com.facebook.user.model.UserKey;
import com.facebook.user.model.UserKeyDeserializer;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.user.profilepic.PicSquareDeserializer;
import com.facebook.user.profilepic.PicSquareUrlWithSize;
import com.facebook.user.profilepic.PicSquareUrlWithSizeDeserializer;
import com.facebook.user.profilepic.ProfilePicUriWithFilePath;
import com.facebook.user.profilepic.ProfilePicUriWithFilePathDeserializer;
import com.facebook.zero.common.ZeroTrafficEnforcementConfig;
import com.facebook.zero.common.ZeroTrafficEnforcementConfigDeserializer;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.google.common.base.Throwables;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Map;
import p000X.AbstractC10760Rg;
import p000X.AbstractC39461ni;
import p000X.AbstractC53796QbS;
import p000X.AbstractC64452vz;
import p000X.AbstractC78133k5;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18Q;
import p000X.C4MV;
import p000X.EnumC39391nP;
import p000X.InterfaceC39491no;

/* loaded from: classes2.dex */
public class FbJsonDeserializer extends JsonDeserializer {
    public Class A00;

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
        try {
            Object objA0a = A0a();
            while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02) {
                if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                    String strA1q = abstractC78133k5.A1q();
                    abstractC78133k5.A22();
                    FbJsonField fbJsonFieldA0Z = A0Z(strA1q);
                    if (fbJsonFieldA0Z != null) {
                        fbJsonFieldA0Z.deserialize(objA0a, abstractC78133k5, c4mv);
                    } else {
                        abstractC78133k5.A2B();
                    }
                }
            }
            if (objA0a instanceof InterfaceC39491no) {
                ((InterfaceC39491no) objA0a).Ci1();
            }
            return objA0a;
        } catch (Exception e) {
            Throwables.propagateIfPossible(e, IOException.class);
            AbstractC53796QbS.A01(abstractC78133k5, this.A00, e);
            throw C0RU.createAndThrow();
        }
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public boolean A0X() {
        return true;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0A;
        FbJsonField fbJsonFieldJsonField;
        FbJsonField fbJsonFieldA0A2;
        FbJsonField fbJsonFieldA0A3;
        FbJsonField fbJsonFieldJsonField2;
        FbJsonField fbJsonFieldA0A4;
        FbJsonField fbJsonFieldA0A5;
        FbJsonField fbJsonFieldJsonField3;
        FbJsonField fbJsonFieldJsonField4;
        if (this instanceof DblLiteCredentialsDeserializer) {
            synchronized (DblLiteCredentialsDeserializer.class) {
                Map map = DblLiteCredentialsDeserializer.A00;
                try {
                    if (map != null) {
                        fbJsonFieldJsonField4 = (FbJsonField) map.get(str);
                        if (fbJsonFieldJsonField4 == null) {
                        }
                        return fbJsonFieldJsonField4;
                    }
                    DblLiteCredentialsDeserializer.A00 = new HashMap();
                    int iHashCode = str.hashCode();
                    if (iHashCode == 115792) {
                        if (str.equals("uid")) {
                            fbJsonFieldJsonField4 = FbJsonField.jsonField(DblLiteCredentials.class.getDeclaredField("userId"), (Class) null, (AbstractC64452vz) null);
                            DblLiteCredentialsDeserializer.A00.put(str, fbJsonFieldJsonField4);
                        }
                        return null;
                    }
                    if (iHashCode == 105002991) {
                        if (str.equals("nonce")) {
                            fbJsonFieldJsonField4 = FbJsonField.jsonField(DblLiteCredentials.class.getDeclaredField("nonce"), (Class) null, (AbstractC64452vz) null);
                            DblLiteCredentialsDeserializer.A00.put(str, fbJsonFieldJsonField4);
                        }
                        return null;
                    }
                    if (iHashCode == 932099235 && str.equals("is_pin_set")) {
                        fbJsonFieldJsonField4 = FbJsonField.jsonField(DblLiteCredentials.class.getDeclaredField("isPinSet"), (Class) null, (AbstractC64452vz) null);
                        DblLiteCredentialsDeserializer.A00.put(str, fbJsonFieldJsonField4);
                    }
                    return null;
                    return fbJsonFieldJsonField4;
                } catch (Exception e) {
                    Throwables.propagate(e);
                    throw C0RU.createAndThrow();
                }
            }
        }
        if (this instanceof ZeroTrafficEnforcementConfigDeserializer) {
            synchronized (ZeroTrafficEnforcementConfigDeserializer.class) {
                Map map2 = ZeroTrafficEnforcementConfigDeserializer.A00;
                try {
                    if (map2 != null) {
                        fbJsonFieldJsonField3 = (FbJsonField) map2.get(str);
                        if (fbJsonFieldJsonField3 == null) {
                        }
                        return fbJsonFieldJsonField3;
                    }
                    ZeroTrafficEnforcementConfigDeserializer.A00 = AnonymousClass001.A0w();
                    int iHashCode2 = str.hashCode();
                    if (iHashCode2 == -2065795074) {
                        if (str.equals("subnets_whitelist")) {
                            fbJsonFieldJsonField3 = FbJsonField.jsonField(ZeroTrafficEnforcementConfig.class.getDeclaredField("mSubnetsWhiteList"), String.class, (AbstractC64452vz) null);
                            ZeroTrafficEnforcementConfigDeserializer.A00.put(str, fbJsonFieldJsonField3);
                        }
                        return null;
                    }
                    if (iHashCode2 == -950238130) {
                        if (str.equals("pass_rate")) {
                            fbJsonFieldJsonField3 = C18Q.A0A(ZeroTrafficEnforcementConfig.class, "mPassRate");
                            ZeroTrafficEnforcementConfigDeserializer.A00.put(str, fbJsonFieldJsonField3);
                        }
                        return null;
                    }
                    if (iHashCode2 == 982346252 && str.equals("torque_enabled")) {
                        fbJsonFieldJsonField3 = C18Q.A0A(ZeroTrafficEnforcementConfig.class, "mTorqueEnabled");
                        ZeroTrafficEnforcementConfigDeserializer.A00.put(str, fbJsonFieldJsonField3);
                    }
                    return null;
                    return fbJsonFieldJsonField3;
                } catch (Exception e2) {
                    Throwables.propagate(e2);
                    throw C0RU.createAndThrow();
                }
            }
        }
        if (this instanceof ProfilePicUriWithFilePathDeserializer) {
            synchronized (ProfilePicUriWithFilePathDeserializer.class) {
                Map map3 = ProfilePicUriWithFilePathDeserializer.A00;
                try {
                    if (map3 != null) {
                        fbJsonFieldA0A5 = (FbJsonField) map3.get(str);
                        if (fbJsonFieldA0A5 == null) {
                        }
                        return fbJsonFieldA0A5;
                    }
                    ProfilePicUriWithFilePathDeserializer.A00 = AnonymousClass001.A0w();
                    int iHashCode3 = str.hashCode();
                    if (iHashCode3 == -1153791349) {
                        if (str.equals("profilePicUri")) {
                            fbJsonFieldA0A5 = C18Q.A0A(ProfilePicUriWithFilePath.class, "profilePicUri");
                            ProfilePicUriWithFilePathDeserializer.A00.put(str, fbJsonFieldA0A5);
                        }
                        return null;
                    }
                    if (iHashCode3 == -735662143 && str.equals("filePath")) {
                        fbJsonFieldA0A5 = C18Q.A0A(ProfilePicUriWithFilePath.class, "filePath");
                        ProfilePicUriWithFilePathDeserializer.A00.put(str, fbJsonFieldA0A5);
                    }
                    return null;
                    return fbJsonFieldA0A5;
                } catch (Exception e3) {
                    Throwables.propagate(e3);
                    throw C0RU.createAndThrow();
                }
            }
        }
        if (this instanceof PicSquareUrlWithSizeDeserializer) {
            synchronized (PicSquareUrlWithSizeDeserializer.class) {
                Map map4 = PicSquareUrlWithSizeDeserializer.A00;
                try {
                    if (map4 != null) {
                        fbJsonFieldA0A4 = (FbJsonField) map4.get(str);
                        if (fbJsonFieldA0A4 == null) {
                        }
                        return fbJsonFieldA0A4;
                    }
                    PicSquareUrlWithSizeDeserializer.A00 = AnonymousClass001.A0w();
                    int iHashCode4 = str.hashCode();
                    if (iHashCode4 == 116079) {
                        if (str.equals("url")) {
                            fbJsonFieldA0A4 = C18Q.A0A(PicSquareUrlWithSize.class, "url");
                            PicSquareUrlWithSizeDeserializer.A00.put(str, fbJsonFieldA0A4);
                        }
                        return null;
                    }
                    if (iHashCode4 == 3530753 && str.equals("size")) {
                        fbJsonFieldA0A4 = C18Q.A0A(PicSquareUrlWithSize.class, "size");
                        PicSquareUrlWithSizeDeserializer.A00.put(str, fbJsonFieldA0A4);
                    }
                    return null;
                    return fbJsonFieldA0A4;
                } catch (Exception e4) {
                    Throwables.propagate(e4);
                    throw C0RU.createAndThrow();
                }
            }
        }
        if (this instanceof PicSquareDeserializer) {
            synchronized (PicSquareDeserializer.class) {
                Map map5 = PicSquareDeserializer.A00;
                try {
                    if (map5 != null) {
                        fbJsonFieldJsonField2 = (FbJsonField) map5.get(str);
                        if (fbJsonFieldJsonField2 == null) {
                        }
                        return fbJsonFieldJsonField2;
                    }
                    PicSquareDeserializer.A00 = AnonymousClass001.A0w();
                    if (str.hashCode() != 151750859 || !str.equals("picSquareUrls")) {
                        return null;
                    }
                    fbJsonFieldJsonField2 = FbJsonField.jsonField(PicSquare.class.getDeclaredField("mPicSquareUrlsWithSizes"), PicSquareUrlWithSize.class, (AbstractC64452vz) null);
                    PicSquareDeserializer.A00.put(str, fbJsonFieldJsonField2);
                    return fbJsonFieldJsonField2;
                } catch (Exception e5) {
                    Throwables.propagate(e5);
                    throw C0RU.createAndThrow();
                }
            }
        }
        if (this instanceof UserKeyDeserializer) {
            synchronized (UserKeyDeserializer.class) {
                Map map6 = UserKeyDeserializer.A00;
                try {
                    if (map6 != null) {
                        fbJsonFieldA0A3 = (FbJsonField) map6.get(str);
                        if (fbJsonFieldA0A3 == null) {
                        }
                        return fbJsonFieldA0A3;
                    }
                    UserKeyDeserializer.A00 = AnonymousClass001.A0w();
                    int iHashCode5 = str.hashCode();
                    if (iHashCode5 == 3355) {
                        if (str.equals("id")) {
                            fbJsonFieldA0A3 = C18Q.A0A(UserKey.class, "id");
                            UserKeyDeserializer.A00.put(str, fbJsonFieldA0A3);
                        }
                        return null;
                    }
                    if (iHashCode5 == 3575610 && str.equals("type")) {
                        fbJsonFieldA0A3 = C18Q.A0A(UserKey.class, "type");
                        UserKeyDeserializer.A00.put(str, fbJsonFieldA0A3);
                    }
                    return null;
                    return fbJsonFieldA0A3;
                } catch (Exception e6) {
                    Throwables.propagate(e6);
                    throw C0RU.createAndThrow();
                }
            }
        }
        if (this instanceof NameDeserializer) {
            synchronized (NameDeserializer.class) {
                Map map7 = NameDeserializer.A00;
                try {
                    if (map7 != null) {
                        fbJsonFieldA0A2 = (FbJsonField) map7.get(str);
                        if (fbJsonFieldA0A2 == null) {
                        }
                        return fbJsonFieldA0A2;
                    }
                    NameDeserializer.A00 = AnonymousClass001.A0w();
                    int iHashCode6 = str.hashCode();
                    if (iHashCode6 == -1459599807) {
                        if (str.equals("lastName")) {
                            fbJsonFieldA0A2 = C18Q.A0A(Name.class, "lastName");
                            NameDeserializer.A00.put(str, fbJsonFieldA0A2);
                        }
                        return null;
                    }
                    if (iHashCode6 == 132835675) {
                        if (str.equals("firstName")) {
                            fbJsonFieldA0A2 = C18Q.A0A(Name.class, "firstName");
                            NameDeserializer.A00.put(str, fbJsonFieldA0A2);
                        }
                        return null;
                    }
                    if (iHashCode6 == 1714148973 && str.equals("displayName")) {
                        fbJsonFieldA0A2 = C18Q.A0A(Name.class, "displayName");
                        NameDeserializer.A00.put(str, fbJsonFieldA0A2);
                    }
                    return null;
                    return fbJsonFieldA0A2;
                } catch (Exception e7) {
                    Throwables.propagate(e7);
                    throw C0RU.createAndThrow();
                }
            }
        }
        if (this instanceof QuickPromotionDefinitionsFetchResultDeserializer) {
            synchronized (QuickPromotionDefinitionsFetchResultDeserializer.class) {
                Map map8 = QuickPromotionDefinitionsFetchResultDeserializer.A00;
                try {
                    if (map8 != null) {
                        fbJsonFieldJsonField = (FbJsonField) map8.get(str);
                        if (fbJsonFieldJsonField == null) {
                        }
                        return fbJsonFieldJsonField;
                    }
                    QuickPromotionDefinitionsFetchResultDeserializer.A00 = AnonymousClass001.A0w();
                    if (str.hashCode() != 994220080 || !str.equals("promotions")) {
                        return null;
                    }
                    fbJsonFieldJsonField = FbJsonField.jsonField(QuickPromotionDefinitionsFetchResult.class.getDeclaredField("quickPromotionDefinitions"), QuickPromotionDefinition.class, (AbstractC64452vz) null);
                    QuickPromotionDefinitionsFetchResultDeserializer.A00.put(str, fbJsonFieldJsonField);
                    return fbJsonFieldJsonField;
                } catch (Exception e8) {
                    Throwables.propagate(e8);
                    throw C0RU.createAndThrow();
                }
            }
        }
        if (!(this instanceof ViewerContextDeserializer)) {
            return null;
        }
        synchronized (ViewerContextDeserializer.class) {
            Map map9 = ViewerContextDeserializer.A00;
            try {
                if (map9 != null) {
                    fbJsonFieldA0A = (FbJsonField) map9.get(str);
                    if (fbJsonFieldA0A == null) {
                    }
                    return fbJsonFieldA0A;
                }
                ViewerContextDeserializer.A00 = AnonymousClass001.A0w();
                switch (str.hashCode()) {
                    case -1956766558:
                        if (str.equals("auth_token")) {
                            fbJsonFieldA0A = C18Q.A0A(ViewerContext.class, "mAuthToken");
                            ViewerContextDeserializer.A00.put(str, fbJsonFieldA0A);
                            return fbJsonFieldA0A;
                        }
                        return null;
                    case -755132278:
                        if (str.equals("session_cookies_string")) {
                            fbJsonFieldA0A = C18Q.A0A(ViewerContext.class, "mSessionCookiesString");
                            ViewerContextDeserializer.A00.put(str, fbJsonFieldA0A);
                            return fbJsonFieldA0A;
                        }
                        return null;
                    case -643092711:
                        if (str.equals("is_room_guest_context")) {
                            fbJsonFieldA0A = C18Q.A0A(ViewerContext.class, "mIsRoomGuestContext");
                            ViewerContextDeserializer.A00.put(str, fbJsonFieldA0A);
                            return fbJsonFieldA0A;
                        }
                        return null;
                    case -265713450:
                        if (str.equals("username")) {
                            fbJsonFieldA0A = C18Q.A0A(ViewerContext.class, "mUsername");
                            ViewerContextDeserializer.A00.put(str, fbJsonFieldA0A);
                            return fbJsonFieldA0A;
                        }
                        return null;
                    case -158868744:
                        if (str.equals("is_pplus_continuity_mode_context")) {
                            fbJsonFieldA0A = C18Q.A0A(ViewerContext.class, "mIsPPlusContinuityModeContext");
                            ViewerContextDeserializer.A00.put(str, fbJsonFieldA0A);
                            return fbJsonFieldA0A;
                        }
                        return null;
                    case -147132913:
                        if (str.equals("user_id")) {
                            fbJsonFieldA0A = C18Q.A0A(ViewerContext.class, "mUserId");
                            ViewerContextDeserializer.A00.put(str, fbJsonFieldA0A);
                            return fbJsonFieldA0A;
                        }
                        return null;
                    case -22145738:
                        if (str.equals("session_key")) {
                            fbJsonFieldA0A = C18Q.A0A(ViewerContext.class, "mSessionKey");
                            ViewerContextDeserializer.A00.put(str, fbJsonFieldA0A);
                            return fbJsonFieldA0A;
                        }
                        return null;
                    case 712167668:
                        if (str.equals("is_page_context")) {
                            fbJsonFieldA0A = C18Q.A0A(ViewerContext.class, "mIsPageContext");
                            ViewerContextDeserializer.A00.put(str, fbJsonFieldA0A);
                            return fbJsonFieldA0A;
                        }
                        return null;
                    case 1074166880:
                        if (str.equals("is_contextual_profile_context")) {
                            fbJsonFieldA0A = C18Q.A0A(ViewerContext.class, "mIsContextualProfileContext");
                            ViewerContextDeserializer.A00.put(str, fbJsonFieldA0A);
                            return fbJsonFieldA0A;
                        }
                        return null;
                    case 1110923763:
                        if (str.equals("is_timeline_view_as_context")) {
                            fbJsonFieldA0A = C18Q.A0A(ViewerContext.class, "mIsTimelineViewAsContext");
                            ViewerContextDeserializer.A00.put(str, fbJsonFieldA0A);
                            return fbJsonFieldA0A;
                        }
                        return null;
                    case 1909773433:
                        if (str.equals("session_secret")) {
                            fbJsonFieldA0A = C18Q.A0A(ViewerContext.class, "mSessionSecret");
                            ViewerContextDeserializer.A00.put(str, fbJsonFieldA0A);
                            return fbJsonFieldA0A;
                        }
                        return null;
                    case 1978113322:
                        if (str.equals("is_groups_anonymous_voice")) {
                            fbJsonFieldA0A = C18Q.A0A(ViewerContext.class, "mIsGroupsAnonymousVoice");
                            ViewerContextDeserializer.A00.put(str, fbJsonFieldA0A);
                            return fbJsonFieldA0A;
                        }
                        return null;
                    default:
                        return null;
                }
            } catch (Exception e9) {
                Throwables.propagate(e9);
                throw C0RU.createAndThrow();
            }
        }
    }

    public Object A0a() throws NoSuchMethodException, SecurityException {
        try {
            Constructor declaredConstructor = this.A00.getDeclaredConstructor(null);
            declaredConstructor.setAccessible(true);
            return declaredConstructor.newInstance(null);
        } catch (NoSuchMethodException e) {
            throw C18N.A0r(AbstractC10760Rg.A0Z(this.A00.getName(), " missing default constructor"), e);
        }
    }
}

package com.facebook.privacy.audience.model;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.facebook.privacy.audience.uafprivacyoption.UAFPrivacyOption;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AbstractC44814L6t;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;
import p000X.SDF;

/* loaded from: classes11.dex */
public class PrivacyOptionsResultDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public PrivacyOptionsResultDeserializer() {
        this.A00 = PrivacyOptionsResult.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:79:0x001b. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (PrivacyOptionsResultDeserializer.class) {
            Map map = A00;
            try {
                if (map == null) {
                    A00 = AnonymousClass001.A0w();
                } else {
                    fbJsonFieldA0B = ECJ.A0B(str, map);
                    if (fbJsonFieldA0B == null) {
                    }
                }
                switch (str.hashCode()) {
                    case -2105073808:
                        if (str.equals("recent_privacy_option")) {
                            fbJsonFieldA0B = C18Q.A0A(PrivacyOptionsResult.class, "recentPrivacyOption");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -2005216697:
                        if (str.equals("friend_list_privacy_options")) {
                            fbJsonFieldA0B = AbstractC44814L6t.A0E(PrivacyOptionsResult.class.getDeclaredField("friendListPrivacyOptions"), UAFPrivacyOption.class);
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1876809333:
                        if (str.equals("is_result_from_server")) {
                            fbJsonFieldA0B = C18Q.A0A(PrivacyOptionsResult.class, "isResultFromServer");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -726622126:
                        if (str.equals("privacy_write_id")) {
                            fbJsonFieldA0B = C18Q.A0A(PrivacyOptionsResult.class, "privacyWriteId");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -549187142:
                        if (str.equals("primary_option_indices")) {
                            fbJsonFieldA0B = AbstractC44814L6t.A0E(PrivacyOptionsResult.class.getDeclaredField("primaryOptionIndices"), Integer.class);
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -390606077:
                        if (str.equals("selected_privacy_option_index")) {
                            fbJsonFieldA0B = C18Q.A0A(PrivacyOptionsResult.class, "selectedPrivacyOptionIndex");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -280668349:
                        if (str.equals("recent_privacy_option_index")) {
                            fbJsonFieldA0B = C18Q.A0A(PrivacyOptionsResult.class, "recentPrivacyOptionIndex");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -17738026:
                        if (str.equals("basic_privacy_options")) {
                            fbJsonFieldA0B = AbstractC44814L6t.A0E(PrivacyOptionsResult.class.getDeclaredField("basicPrivacyOptions"), UAFPrivacyOption.class);
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 863071024:
                        if (str.equals("selected_privacy_option")) {
                            fbJsonFieldA0B = C18Q.A0A(PrivacyOptionsResult.class, "selectedPrivacyOption");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 935556163:
                        if (str.equals("default_privacy_info")) {
                            fbJsonFieldA0B = C18Q.A0A(PrivacyOptionsResult.class, "defaultPrivacyInfo");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1016542495:
                        if (str.equals("expandable_privacy_option_indices")) {
                            fbJsonFieldA0B = AbstractC44814L6t.A0E(PrivacyOptionsResult.class.getDeclaredField("expandablePrivacyOptionIndices"), Integer.class);
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1135033382:
                        if (str.equals("is_selected_option_external")) {
                            fbJsonFieldA0B = C18Q.A0A(PrivacyOptionsResult.class, "isSelectedOptionExternal");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1753936376:
                        if (str.equals("privacy_scope_for_composer")) {
                            fbJsonFieldA0B = C18Q.A0A(PrivacyOptionsResult.class, "privacyScopeForComposer");
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1983599621:
                        if (str.equals("audience_picker_description_override")) {
                            fbJsonFieldA0B = AbstractC44814L6t.A0E(PrivacyOptionsResult.class.getDeclaredField("audiencePickerDescriptionFromServer"), SDF.class);
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    default:
                        fbJsonFieldA0B = null;
                        break;
                }
            } catch (Exception e) {
                Throwables.propagate(e);
                throw C0RU.createAndThrow();
            }
        }
        return fbJsonFieldA0B;
    }
}

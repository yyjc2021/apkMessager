package com.facebook.traffic.ttrc;

import android.text.TextUtils;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import p000X.C0RU;
import p000X.C18960nH;
import p000X.C45U;

/* loaded from: classes4.dex */
public class TrafficTtrcMobileConfigParser {
    public static final String TAG = "TrafficTtrcMobileConfigParser";
    public final AtomicReference mMarkerIds = new AtomicReference(new MarkerIds());

    /* renamed from: _UL__ULSEP_com_facebook_traffic_ttrc_TrafficTtrcMobileConfigParser_ULSEP_FACTORY_METHOD */
    public static final TrafficTtrcMobileConfigParser m361xb8d2e65b(int i, C45U c45u, Object obj) {
        return new TrafficTtrcMobileConfigParser();
    }

    public Set parseMarkerIds(String str) {
        Object obj = this.mMarkerIds.get();
        if (obj == null) {
            Preconditions.checkNotNull(obj);
            throw C0RU.createAndThrow();
        }
        if (!Objects.equal(((MarkerIds) obj).mMarkerIdsString, str)) {
            this.mMarkerIds.set(new MarkerIds(str));
        }
        return ((MarkerIds) this.mMarkerIds.get()).mMarkerIds;
    }

    public class MarkerIds {
        public static final String DELIMITER = "[, ]";
        public static final String EMPTY_STRING = "";
        public final Set mMarkerIds;
        public final String mMarkerIdsString;

        public MarkerIds(String str) {
            this.mMarkerIdsString = str;
            this.mMarkerIds = parseMarkerIds(str);
        }

        public static Set parseMarkerIds(String str) {
            HashSet hashSet;
            if (TextUtils.isEmpty(str)) {
                hashSet = new HashSet(0);
            } else {
                hashSet = new HashSet();
                for (String str2 : str.split(DELIMITER)) {
                    try {
                        hashSet.add(Integer.valueOf(Integer.parseInt(str2)));
                    } catch (NumberFormatException e) {
                        C18960nH.A0K(TrafficTtrcMobileConfigParser.TAG, "Invalid QPL marker ID %s from MC (%s)", e, str2, str);
                    }
                }
            }
            return hashSet;
        }

        public MarkerIds() {
            this("");
        }
    }
}

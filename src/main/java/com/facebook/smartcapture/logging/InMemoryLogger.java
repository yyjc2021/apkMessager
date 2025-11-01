package com.facebook.smartcapture.logging;

import java.math.BigDecimal;
import java.math.RoundingMode;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AbstractC44810L6p;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.C24750yX;

/* loaded from: classes10.dex */
public final class InMemoryLogger {
    public JSONArray log;
    public final SmartCaptureLogger logger;
    public final long referenceTime;
    public final TimestampProvider timestamp;

    public InMemoryLogger(SmartCaptureLogger smartCaptureLogger) {
        C24750yX.A0G(smartCaptureLogger, 1);
        this.log = AbstractC44810L6p.A12();
        this.timestamp = TimestampProvider.INSTANCE;
        this.logger = smartCaptureLogger;
        this.referenceTime = System.currentTimeMillis();
    }

    public final LogEntryBuilder addEntry(String str) {
        C24750yX.A0G(str, 0);
        return new LogEntryBuilder(this, str, (System.currentTimeMillis() - this.referenceTime) / 1000.0f);
    }

    public final synchronized void clear() {
        this.log = AbstractC44810L6p.A12();
    }

    public final synchronized void logJson(JSONObject jSONObject) {
        C24750yX.A0G(jSONObject, 0);
        this.log.put(jSONObject);
    }

    public final void logJsonError(String str, JSONException jSONException) {
        C24750yX.A0G(str, 0);
        this.logger.logError(str, jSONException);
    }

    public synchronized String toString() {
        return C24750yX.A03(this.log);
    }

    public final class LogEntryBuilder {
        public final RoundingMode TIMESTAMP_ROUNDING_MODE;
        public final int TIMESTAMP_SCALE;
        public final String event;
        public final JSONObject json;
        public final /* synthetic */ InMemoryLogger this$0;

        public LogEntryBuilder(InMemoryLogger inMemoryLogger, String str, float f) throws JSONException {
            C24750yX.A0G(str, 2);
            this.this$0 = inMemoryLogger;
            this.event = str;
            this.TIMESTAMP_SCALE = 3;
            RoundingMode roundingMode = RoundingMode.HALF_UP;
            this.TIMESTAMP_ROUNDING_MODE = roundingMode;
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            this.json = jSONObjectA15;
            try {
                jSONObjectA15.put(str, BigDecimal.valueOf(f).setScale(3, roundingMode));
            } catch (JSONException e) {
                this.this$0.logJsonError(this.event, e);
            }
        }

        public final LogEntryBuilder put(String str, String str2) {
            C24750yX.A0G(str, 0);
            try {
                this.json.put(str, str2);
                return this;
            } catch (JSONException e) {
                this.this$0.logJsonError(this.event, e);
                return this;
            }
        }

        public final void submit() {
            this.this$0.logJson(this.json);
        }

        public final LogEntryBuilder put(String str, boolean z) {
            C24750yX.A0G(str, 0);
            try {
                this.json.put(str, z);
                return this;
            } catch (JSONException e) {
                this.this$0.logJsonError(this.event, e);
                return this;
            }
        }

        public final LogEntryBuilder put(String str, Object obj) {
            C24750yX.A0G(str, 0);
            try {
                this.json.put(str, obj);
                return this;
            } catch (JSONException e) {
                this.this$0.logJsonError(this.event, e);
                return this;
            }
        }

        public final LogEntryBuilder put(String str, int i) {
            C24750yX.A0G(str, 0);
            try {
                this.json.put(str, i);
                return this;
            } catch (JSONException e) {
                this.this$0.logJsonError(this.event, e);
                return this;
            }
        }
    }

    public InMemoryLogger(SmartCaptureLogger smartCaptureLogger, TimestampProvider timestampProvider) {
        C18P.A1I(smartCaptureLogger, timestampProvider);
        this.log = AbstractC44810L6p.A12();
        this.timestamp = timestampProvider;
        this.logger = smartCaptureLogger;
        this.referenceTime = System.currentTimeMillis();
    }
}
